package com.john.qbank;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.webkit.WebViewAssetLoader;

import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * QBank shell. The web app ships inside the APK under assets/www. Updates published to
 * GitHub are downloaded by {@link Updater} into files/ota/current/www; any file listed in
 * that folder's manifest is served in place of the built-in copy. Everything is served
 * from the same https origin, so IndexedDB progress is untouched by an update.
 */
public class MainActivity extends Activity {
    static final int SHELL_VERSION = 3;
    static final String ORIGIN = "https://appassets.androidplatform.net";
    static final String START_URL = ORIGIN + "/assets/www/index.html";
    private static final int FILE_CHOOSER = 4711;

    private WebView web;
    private ValueCallback<Uri[]> pendingFileCallback;
    Updater updater;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        updater = new Updater(this);
        updater.onLaunch();   // reverts an update that failed to start twice

        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(true);
        s.setTextZoom(100);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);

        final WebViewAssetLoader.AssetsPathHandler assets = new WebViewAssetLoader.AssetsPathHandler(this);
        final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.PathHandler() {
                    @Override
                    public WebResourceResponse handle(String path) {
                        WebResourceResponse r = serveOverride(path);
                        return r != null ? r : assets.handle(path);
                    }
                })
                .build();

        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return loader.shouldInterceptRequest(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri u = request.getUrl();
                if ("appassets.androidplatform.net".equals(u.getHost())) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) { }
                return true;
            }
        });

        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> cb, FileChooserParams params) {
                if (pendingFileCallback != null) pendingFileCallback.onReceiveValue(null);
                pendingFileCallback = cb;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");
                i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                try {
                    startActivityForResult(Intent.createChooser(i, "Select files"), FILE_CHOOSER);
                } catch (Exception e) {
                    pendingFileCallback = null;
                    cb.onReceiveValue(null);
                    return false;
                }
                return true;
            }
        });

        web.addJavascriptInterface(new Bridge(), "QBAndroid");
        web.loadUrl(START_URL);
        updater.scheduleBackgroundCheck();
    }

    /** Serve "www/..." from the downloaded update when that file is part of it. */
    private WebResourceResponse serveOverride(String path) {
        if (!path.startsWith("www/")) return null;
        String rel = path.substring(4);
        int q = rel.indexOf('?');
        if (q >= 0) rel = rel.substring(0, q);
        File f = updater.overrideFile(rel);
        if (f == null) return null;
        try {
            InputStream in = new FileInputStream(f);
            WebResourceResponse r = new WebResourceResponse(mimeOf(rel), null, in);
            Map<String, String> hdr = new HashMap<>();
            hdr.put("Cache-Control", "no-cache");
            hdr.put("Access-Control-Allow-Origin", "*");
            r.setResponseHeaders(hdr);
            return r;
        } catch (Exception e) {
            return null;
        }
    }

    static String mimeOf(String name) {
        String n = name.toLowerCase();
        if (n.endsWith(".html")) return "text/html";
        if (n.endsWith(".js")) return "text/javascript";
        if (n.endsWith(".css")) return "text/css";
        if (n.endsWith(".json")) return "application/json";
        if (n.endsWith(".webp")) return "image/webp";
        if (n.endsWith(".png")) return "image/png";
        if (n.endsWith(".jpg") || n.endsWith(".jpeg")) return "image/jpeg";
        if (n.endsWith(".svg")) return "image/svg+xml";
        if (n.endsWith(".gif")) return "image/gif";
        if (n.endsWith(".woff2")) return "font/woff2";
        if (n.endsWith(".woff")) return "font/woff";
        if (n.endsWith(".ttf")) return "font/ttf";
        if (n.endsWith(".md") || n.endsWith(".txt")) return "text/plain";
        return "application/octet-stream";
    }

    /** Send a JSON object to window.QBUpdate.onStatus in the page. */
    void notifyPage(final JSONObject status) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (web == null) return;
                String js = "window.QBUpdate && window.QBUpdate.onStatus(" + JSONObject.quote(status.toString()) + ")";
                web.evaluateJavascript(js, null);
            }
        });
    }

    void reloadPage() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() { if (web != null) { updater.beforeLoad(); web.loadUrl(START_URL); } }
        });
    }

    /** Close the app completely and start it again (used after an update). */
    void relaunch() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    Intent i = getPackageManager().getLaunchIntentForPackage(getPackageName());
                    if (i == null) { reloadPage(); return; }
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                    finishAffinity();
                    Runtime.getRuntime().exit(0);
                } catch (Exception e) {
                    reloadPage();
                }
            }
        });
    }

    void toast(final String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() { Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show(); }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == FILE_CHOOSER) {
            if (pendingFileCallback == null) return;
            Uri[] result = null;
            if (resultCode == RESULT_OK && data != null) {
                if (data.getClipData() != null) {
                    int n = data.getClipData().getItemCount();
                    result = new Uri[n];
                    for (int i = 0; i < n; i++) result[i] = data.getClipData().getItemAt(i).getUri();
                } else if (data.getData() != null) {
                    result = new Uri[]{data.getData()};
                }
            }
            pendingFileCallback.onReceiveValue(result);
            pendingFileCallback = null;
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && web != null && web.canGoBack()) {
            web.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /** Methods callable from JavaScript as window.QBAndroid.*. */
    private class Bridge {
        @JavascriptInterface
        public void saveFile(final String name, String content) {
            try {
                ContentValues v = new ContentValues();
                v.put(MediaStore.MediaColumns.DISPLAY_NAME, name);
                v.put(MediaStore.MediaColumns.MIME_TYPE, "application/json");
                Uri base;
                if (Build.VERSION.SDK_INT >= 29) {
                    v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                    base = MediaStore.Downloads.getContentUri("external_primary");
                } else {
                    base = MediaStore.Files.getContentUri("external");
                }
                Uri uri = getContentResolver().insert(base, v);
                if (uri == null) throw new Exception("MediaStore rejected file");
                try (OutputStream os = getContentResolver().openOutputStream(uri)) {
                    os.write(content.getBytes(StandardCharsets.UTF_8));
                }
                toast("Saved to Downloads: " + name);
            } catch (final Exception e) {
                toast("Save failed: " + e.getMessage());
            }
        }

        @JavascriptInterface
        public int shellVersion() { return SHELL_VERSION; }

        @JavascriptInterface
        public String updateInfo() { return updater.info().toString(); }

        @JavascriptInterface
        public void setUpdateConfig(String owner, String repo, String branch, String token) {
            updater.setConfig(owner, repo, branch, token);
        }

        @JavascriptInterface
        public void checkForUpdate() { updater.checkAsync(true); }

        @JavascriptInterface
        public void restartApp() { relaunch(); }

        @JavascriptInterface
        public void resetToBuiltIn() {
            updater.clearInstalled();
            relaunch();
        }

        /** The page calls this once it has loaded its data; it clears the start-up watchdog. */
        @JavascriptInterface
        public void bootOk() { updater.bootOk(); }
    }

    SharedPreferences prefs() { return getSharedPreferences("qbank", MODE_PRIVATE); }
}
