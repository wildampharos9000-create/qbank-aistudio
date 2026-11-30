package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.repository.FigureLoadResult
import com.example.ui.theme.QBankTheme
import java.io.File

/**
 * On-demand diagram card for Phase 9.
 * Loads only once the card approaches or enters the visible window, renders a down-sampled
 * Bitmap from the disk cache or GitHub, and opens a fullscreen pinch-zoom viewer on tap.
 */
@Composable
fun ReaderFigureCard(
    folder: String,
    file: String,
    caption: String,
    figureLoader: (suspend (folder: String, file: String, reqWidthPx: Int) -> FigureLoadResult)?,
    figureZoomLoader: (suspend (file: File, maxWidthPx: Int) -> Bitmap?)? = null,
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val view = LocalView.current
    val density = LocalDensity.current
    val reqWidthPx = remember(view.width, density) {
        val fallbackPx = with(density) { 400.dp.roundToPx() }
        val w = view.width
        if (w > 0) (w - with(density) { 40.dp.roundToPx() }).coerceAtLeast(360) else fallbackPx
    }

    var shouldLoad by remember(folder, file) { mutableStateOf(false) }
    var retryTick by remember(folder, file) { mutableStateOf(0) }
    var isLoading by remember(folder, file) { mutableStateOf(false) }
    var result by remember(folder, file) { mutableStateOf<FigureLoadResult?>(null) }
    var showZoomDialog by remember(folder, file) { mutableStateOf(false) }

    LaunchedEffect(folder, file, shouldLoad, retryTick, figureLoader) {
        if (!shouldLoad || figureLoader == null || result != null) return@LaunchedEffect
        isLoading = true
        result = figureLoader(folder, file, reqWidthPx)
        isLoading = false
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = modifier
            .fillMaxWidth()
            .onGloballyPositioned { coords ->
                if (!shouldLoad && figureLoader != null) {
                    val bounds = coords.boundsInWindow()
                    val viewportH = view.height.takeIf { it > 0 }?.toFloat() ?: 2200f
                    val prefetchBuffer = 450f
                    if (bounds.top <= viewportH + prefetchBuffer && bounds.bottom >= -prefetchBuffer) {
                        shouldLoad = true
                    }
                }
            },
    ) {
        when (val res = result) {
            is FigureLoadResult.Loaded -> {
                val imageBitmap = remember(res.bitmap) { res.bitmap.asImageBitmap() }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showZoomDialog = true }
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center,
                    ) {
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = caption.ifBlank { file },
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 420.dp),
                        )
                        Surface(
                            color = Color.Black.copy(alpha = 0.52f),
                            shape = CircleShape,
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ZoomIn,
                                contentDescription = "Zoom figure",
                                tint = Color.White,
                                modifier = Modifier
                                    .padding(6.dp)
                                    .size(16.dp),
                            )
                        }
                    }
                    if (caption.isNotBlank()) {
                        Text(
                            text = caption,
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 4.dp),
                        )
                    }
                }

                if (showZoomDialog) {
                    FigureFullscreenViewer(
                        initialBitmap = res.bitmap,
                        cachedFile = res.cachedFile,
                        caption = caption.ifBlank { file },
                        figureZoomLoader = figureZoomLoader,
                        onDismiss = { showZoomDialog = false },
                    )
                }
            }

            is FigureLoadResult.NeedsToken -> {
                FigurePlaceholderRow(
                    icon = Icons.Outlined.Image,
                    title = if (caption.isBlank()) "Figure" else "Figure: $caption",
                    subtitle = "Connect GitHub in Settings to see figures",
                    modifier = Modifier.clickable {
                        result = null
                        shouldLoad = true
                        retryTick++
                    },
                )
            }

            is FigureLoadResult.Unavailable -> {
                FigurePlaceholderRow(
                    icon = Icons.Outlined.BrokenImage,
                    title = if (caption.isBlank()) "Figure unavailable offline" else "Figure: $caption",
                    subtitle = "Connect GitHub in Settings to see figures · Tap to retry",
                    modifier = Modifier.clickable {
                        result = null
                        shouldLoad = true
                        retryTick++
                    },
                )
            }

            null -> {
                if (isLoading) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                        )
                        Text(
                            text = if (caption.isBlank()) "Loading figure…" else "Loading figure: $caption…",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                } else {
                    FigurePlaceholderRow(
                        icon = Icons.Outlined.Image,
                        title = if (caption.isBlank()) "Figure" else "Figure: $caption",
                        subtitle = if (figureLoader == null) {
                            "Connect GitHub in Settings to see figures"
                        } else {
                            "Diagram loads when scrolled into view"
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun FigurePlaceholderRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FigureFullscreenViewer(
    initialBitmap: Bitmap,
    cachedFile: File,
    caption: String,
    figureZoomLoader: (suspend (file: File, maxWidthPx: Int) -> Bitmap?)?,
    onDismiss: () -> Unit,
) {
    var displayBitmap by remember(initialBitmap) { mutableStateOf(initialBitmap) }
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    LaunchedEffect(cachedFile, figureZoomLoader) {
        if (figureZoomLoader != null) {
            val hiRes = figureZoomLoader(cachedFile, 2048)
            if (hiRes != null) displayBitmap = hiRes
        }
    }

    val transformableState = rememberTransformableState { zoomChange, panChange, _ ->
        val nextScale = (scale * zoomChange).coerceIn(1f, 5f)
        scale = nextScale
        offset = if (nextScale <= 1.01f) {
            Offset.Zero
        } else {
            offset + panChange
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.94f)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .transformable(state = transformableState),
                contentAlignment = Alignment.Center,
            ) {
                val imageBitmap = remember(displayBitmap) { displayBitmap.asImageBitmap() }
                Image(
                    bitmap = imageBitmap,
                    contentDescription = caption,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offset.x,
                            translationY = offset.y,
                        )
                        .background(Color.White),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .align(Alignment.TopCenter),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    color = Color.Black.copy(alpha = 0.55f),
                    shape = CircleShape,
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close figure viewer",
                            tint = Color.White,
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                if (scale > 1.05f) {
                    Surface(
                        color = Color.Black.copy(alpha = 0.55f),
                        shape = CircleShape,
                    ) {
                        IconButton(
                            onClick = {
                                scale = 1f
                                offset = Offset.Zero
                            },
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = "Reset zoom",
                                tint = Color.White,
                            )
                        }
                    }
                }
            }

            if (caption.isNotBlank()) {
                Surface(
                    color = Color.Black.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 20.dp, vertical = 24.dp),
                ) {
                    Text(
                        text = caption,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    )
                }
            }
        }
    }
}
