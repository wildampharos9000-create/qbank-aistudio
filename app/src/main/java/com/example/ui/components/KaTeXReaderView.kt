package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color as AndroidColor
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.repository.FigureLoadResult
import com.example.domain.ReaderHtmlEngine
import com.example.ui.theme.QBankTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import java.io.FileInputStream

/**
 * Converts a Jetpack Compose [Color] into a CSS `#rrggbb` hex string.
 */
internal fun Color.toCssHex(): String {
    val rgb = toArgb() and 0x00FFFFFF
    return String.format("#%06x", rgb)
}

@Composable
internal fun rememberReaderThemePalette(): ReaderHtmlEngine.ThemePalette {
    val scheme = MaterialTheme.colorScheme
    val extras = QBankTheme.extras
    val isDark = scheme.surface.luminance() < 0.5f
    return remember(scheme, extras, isDark) {
        ReaderHtmlEngine.ThemePalette(
            surface = scheme.surface.toCssHex(),
            surfaceContainerLow = scheme.surfaceContainerLow.toCssHex(),
            surfaceContainer = scheme.surfaceContainer.toCssHex(),
            surfaceContainerHigh = scheme.surfaceContainerHigh.toCssHex(),
            onSurface = scheme.onSurface.toCssHex(),
            onSurfaceVariant = scheme.onSurfaceVariant.toCssHex(),
            primary = scheme.primary.toCssHex(),
            primaryContainer = scheme.primaryContainer.toCssHex(),
            onPrimaryContainer = scheme.onPrimaryContainer.toCssHex(),
            outlineVariant = scheme.outlineVariant.toCssHex(),
            good = extras.good.toCssHex(),
            warn = extras.warn.toCssHex(),
            bad = extras.bad.toCssHex(),
            info = extras.info.toCssHex(),
            isDark = isDark,
        )
    }
}

/**
 * Serves bundled offline KaTeX CSS/JS/woff2 fonts directly from APK `assets/katex/`.
 * Zero network calls are ever made for math rendering.
 */
private fun interceptKatexAsset(context: Context, url: String): WebResourceResponse? {
    if (!url.startsWith(ReaderHtmlEngine.KATEX_PREFIX)) return null
    val rel = url.removePrefix(ReaderHtmlEngine.KATEX_PREFIX).substringBefore('?').substringBefore('#')
    if (rel.isBlank() || rel.contains("..") || rel.startsWith("/")) return null
    val mime = when {
        rel.endsWith(".css", ignoreCase = true) -> "text/css"
        rel.endsWith(".js", ignoreCase = true) -> "application/javascript"
        rel.endsWith(".woff2", ignoreCase = true) -> "font/woff2"
        rel.endsWith(".woff", ignoreCase = true) -> "font/woff"
        rel.endsWith(".ttf", ignoreCase = true) -> "font/ttf"
        else -> "application/octet-stream"
    }
    return runCatching {
        val stream = context.assets.open("katex/$rel")
        WebResourceResponse(mime, "UTF-8", stream)
    }.getOrNull()
}

private fun mimeForImageFile(name: String): String {
    val lower = name.lowercase()
    return when {
        lower.endsWith(".webp") -> "image/webp"
        lower.endsWith(".png") -> "image/png"
        lower.endsWith(".jpg") || lower.endsWith(".jpeg") -> "image/jpeg"
        lower.endsWith(".gif") -> "image/gif"
        lower.endsWith(".svg") -> "image/svg+xml"
        else -> "image/png"
    }
}

/**
 * Imperative controller for jumping to a Table of Contents heading inside [KaTeXArticleReaderView].
 */
@Stable
class KaTeXReaderController {
    internal var webView: WebView? = null

    fun scrollToHeading(index: Int, normalizedKey: String) {
        val wv = webView ?: return
        val keyJson = JSONObject.quote(normalizedKey)
        wv.evaluateJavascript("window.qbankScrollToHeading($index, $keyJson);", null)
    }
}

@Composable
fun rememberKaTeXReaderController(): KaTeXReaderController = remember { KaTeXReaderController() }

/**
 * Full-screen offline Obsidian Markdown + KaTeX reading-pack viewer backed by a local WebView.
 *
 * - Renders real KaTeX equations (fractions, radicals, integrals, limits, aligned blocks) offline.
 * - Supports nested & foldable Obsidian callouts, clickable footnotes, tables, numbered lists,
 *   clickable wikilinks, and tap-to-zoom figures bridged back to native Compose.
 * - Synchronizes theme palette, font size, serif toggle, scroll progress, and done state live.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun KaTeXArticleReaderView(
    notePath: String,
    markdown: String,
    fontSizeSp: Float,
    useSerif: Boolean,
    boardGroup: String,
    yearLabel: String,
    showDoneCard: Boolean,
    isPackDone: Boolean,
    initialScrollFraction: Float,
    targetHeading: String?,
    noteFolder: String,
    resolveLink: (String) -> Boolean,
    onLinkClick: (String) -> Unit,
    onOpenFigure: (file: String, caption: String) -> Unit,
    onScrollChanged: (fraction: Float, activeHeading: String) -> Unit,
    onTogglePackDone: () -> Unit,
    controller: KaTeXReaderController = rememberKaTeXReaderController(),
    figureLoader: (suspend (folder: String, file: String, reqWidthPx: Int) -> FigureLoadResult)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = rememberReaderThemePalette()
    val compiled = remember(notePath, markdown) {
        ReaderHtmlEngine.compileMarkdown(markdown, resolveLink)
    }
    // Build HTML with initial prefs; subsequent font/serif/done changes update live via JS
    val htmlDocument = remember(notePath, compiled, palette, boardGroup, yearLabel, showDoneCard) {
        ReaderHtmlEngine.buildArticleDocument(
            compiled = compiled,
            palette = palette,
            fontSizeSp = fontSizeSp,
            useSerif = useSerif,
            boardGroup = boardGroup,
            yearLabel = yearLabel,
            showDoneCard = showDoneCard,
            isPackDone = isPackDone,
        )
    }

    val latestOnLinkClick by rememberUpdatedState(onLinkClick)
    val latestOnOpenFigure by rememberUpdatedState(onOpenFigure)
    val latestOnScrollChanged by rememberUpdatedState(onScrollChanged)
    val latestOnTogglePackDone by rememberUpdatedState(onTogglePackDone)
    val latestNoteFolder by rememberUpdatedState(noteFolder)
    val latestFigureLoader by rememberUpdatedState(figureLoader)
    val latestInitialFrac by rememberUpdatedState(initialScrollFraction)
    val latestTargetHeading by rememberUpdatedState(targetHeading)
    val latestFontSizeSp by rememberUpdatedState(fontSizeSp)
    val latestUseSerif by rememberUpdatedState(useSerif)
    val latestIsPackDone by rememberUpdatedState(isPackDone)

    val mainHandler = remember { Handler(Looper.getMainLooper()) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var loadedDocKey by remember { mutableStateOf<String?>(null) }
    val surfaceArgb = MaterialTheme.colorScheme.surface.toArgb()

    // Live typography updates without reloading the document or losing scroll position
    LaunchedEffect(fontSizeSp, useSerif, webViewRef) {
        webViewRef?.evaluateJavascript("window.qbankUpdatePrefs($fontSizeSp, $useSerif);", null)
    }

    // Live done-card state updates without reloading
    LaunchedEffect(isPackDone, webViewRef) {
        webViewRef?.evaluateJavascript("window.qbankSetDoneState($isPackDone);", null)
    }

    DisposableEffect(Unit) {
        onDispose {
            controller.webView = null
            webViewRef?.let { wv ->
                wv.removeJavascriptInterface("QBankBridge")
                wv.stopLoading()
                wv.destroy()
            }
            webViewRef = null
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                setBackgroundColor(surfaceArgb)
                isVerticalScrollBarEnabled = true
                isHorizontalScrollBarEnabled = false
                overScrollMode = WebView.OVER_SCROLL_IF_CONTENT_SCROLLS
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = false
                    allowFileAccess = false
                    allowContentAccess = false
                    builtInZoomControls = false
                    displayZoomControls = false
                    setSupportZoom(false)
                    useWideViewPort = true
                    loadWithOverviewMode = true
                    cacheMode = WebSettings.LOAD_NO_CACHE
                    mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                    textZoom = 100
                }

                addJavascriptInterface(
                    object {
                        @JavascriptInterface
                        fun openWikilink(target: String) {
                            mainHandler.post { latestOnLinkClick(target) }
                        }

                        @JavascriptInterface
                        fun openFigure(file: String, caption: String) {
                            mainHandler.post { latestOnOpenFigure(file, caption) }
                        }

                        @JavascriptInterface
                        fun onScroll(fraction: Float, activeHeading: String) {
                            mainHandler.post { latestOnScrollChanged(fraction.coerceIn(0f, 1f), activeHeading) }
                        }

                        @JavascriptInterface
                        fun onToggleDone() {
                            mainHandler.post { latestOnTogglePackDone() }
                        }
                    },
                    "QBankBridge",
                )

                webViewClient = object : WebViewClient() {
                    override fun shouldInterceptRequest(
                        view: WebView,
                        request: WebResourceRequest,
                    ): WebResourceResponse? {
                        val url = request.url.toString()
                        interceptKatexAsset(context, url)?.let { return it }

                        if (url.startsWith(ReaderHtmlEngine.FIGURE_ENDPOINT)) {
                            val file = request.url.getQueryParameter("file")?.trim().orEmpty()
                            val loader = latestFigureLoader
                            if (file.isNotEmpty() && loader != null) {
                                val result = runBlocking(Dispatchers.IO) {
                                    runCatching { loader(latestNoteFolder, file, 1200) }.getOrNull()
                                }
                                if (result is FigureLoadResult.Loaded && result.cachedFile.exists()) {
                                    return runCatching {
                                        WebResourceResponse(
                                            mimeForImageFile(result.cachedFile.name),
                                            null,
                                            FileInputStream(result.cachedFile),
                                        )
                                    }.getOrNull()
                                }
                            }
                            return WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", emptyMap(), null)
                        }
                        return super.shouldInterceptRequest(view, request)
                    }

                    override fun shouldOverrideUrlLoading(
                        view: WebView,
                        request: WebResourceRequest,
                    ): Boolean {
                        val uri = request.url
                        val scheme = uri.scheme?.lowercase().orEmpty()
                        if (scheme == "http" || scheme == "https") {
                            if (uri.host == "qbank.local") return false
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }
                                context.startActivity(intent)
                            }
                            return true
                        }
                        return true
                    }

                    override fun onPageFinished(view: WebView, url: String?) {
                        super.onPageFinished(view, url)
                        view.evaluateJavascript(
                            "window.qbankUpdatePrefs($latestFontSizeSp, $latestUseSerif); window.qbankSetDoneState($latestIsPackDone);",
                            null,
                        )
                        val heading = latestTargetHeading?.trim().orEmpty()
                        if (heading.isNotEmpty()) {
                            val quoted = JSONObject.quote(heading)
                            view.evaluateJavascript("window.qbankScrollToHeading(-1, $quoted);", null)
                        } else if (latestInitialFrac > 0.01f) {
                            view.evaluateJavascript("window.qbankScrollToFraction($latestInitialFrac);", null)
                        }
                    }
                }

                webViewRef = this
                controller.webView = this
            }
        },
        update = { wv ->
            wv.setBackgroundColor(surfaceArgb)
            controller.webView = wv
            val docKey = "$notePath|${htmlDocument.hashCode()}"
            if (loadedDocKey != docKey) {
                loadedDocKey = docKey
                wv.loadDataWithBaseURL(
                    "${ReaderHtmlEngine.VIRTUAL_HOST}/",
                    htmlDocument,
                    "text/html",
                    "UTF-8",
                    null,
                )
            }
        },
    )
}

/**
 * Compact, auto-sizing offline KaTeX display formula block for Drills, Solving Guides, and Recall cards.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun KaTeXFormulaBlock(
    tex: String,
    fontSizeSp: Float = 16f,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    val cleanTex = tex.trim()
    if (cleanTex.isEmpty()) return

    val textHex = remember(contentColor) { contentColor.toCssHex() }
    val bgHex = remember(containerColor) { containerColor.toCssHex() }
    val bgArgb = remember(containerColor) { containerColor.toArgb() }
    val html = remember(cleanTex, textHex, bgHex, fontSizeSp) {
        ReaderHtmlEngine.buildFormulaSnippetHtml(
            rawTex = cleanTex,
            textColorHex = textHex,
            bgColorHex = bgHex,
            fontSizeSp = fontSizeSp,
            displayMode = true,
        )
    }

    var heightDp by remember(cleanTex) { mutableIntStateOf(52) }
    val mainHandler = remember { Handler(Looper.getMainLooper()) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var loadedHash by remember { mutableIntStateOf(0) }

    DisposableEffect(Unit) {
        onDispose {
            webViewRef?.let { wv ->
                wv.removeJavascriptInterface("FormulaBridge")
                wv.stopLoading()
                wv.destroy()
            }
            webViewRef = null
        }
    }

    AndroidView(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp),
        factory = { context ->
            WebView(context).apply {
                setBackgroundColor(if (bgArgb == 0) AndroidColor.TRANSPARENT else bgArgb)
                isVerticalScrollBarEnabled = false
                isHorizontalScrollBarEnabled = true
                overScrollMode = WebView.OVER_SCROLL_NEVER
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = false
                    allowFileAccess = false
                    allowContentAccess = false
                    builtInZoomControls = false
                    displayZoomControls = false
                    setSupportZoom(false)
                    cacheMode = WebSettings.LOAD_NO_CACHE
                    textZoom = 100
                }
                addJavascriptInterface(
                    object {
                        @JavascriptInterface
                        fun onHeight(px: Int) {
                            mainHandler.post {
                                val clamped = px.coerceIn(40, 340)
                                if (clamped != heightDp) {
                                    heightDp = clamped
                                }
                            }
                        }
                    },
                    "FormulaBridge",
                )
                webViewClient = object : WebViewClient() {
                    override fun shouldInterceptRequest(
                        view: WebView,
                        request: WebResourceRequest,
                    ): WebResourceResponse? {
                        return interceptKatexAsset(context, request.url.toString())
                            ?: super.shouldInterceptRequest(view, request)
                    }
                }
                webViewRef = this
            }
        },
        update = { wv ->
            wv.setBackgroundColor(if (bgArgb == 0) AndroidColor.TRANSPARENT else bgArgb)
            val h = html.hashCode()
            if (loadedHash != h) {
                loadedHash = h
                wv.loadDataWithBaseURL(
                    "${ReaderHtmlEngine.VIRTUAL_HOST}/",
                    html,
                    "text/html",
                    "UTF-8",
                    null,
                )
            }
        },
    )
}
