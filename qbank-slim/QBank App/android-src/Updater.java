package com.john.qbank;

import android.content.SharedPreferences;
import android.net.Uri;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Downloads app updates from a GitHub repository.
 *
 * Repository layout (written by tools/publish.js):
 *   app/manifest.json   {"version": "20261106-2310", "minShell": 2, "notes": "...",
 *                         "files": {"index.html": {"sha": "<sha1>", "size": 1859}, ...}}
 *   app/www/...          the web app, same tree as web/ on the PC
 *
 * Only files whose hash differs from the copy built into the APK are downloaded. They are
 * written to files/ota/stage and swapped into files/ota/current in one rename, so a failed
 * or interrupted download never leaves a half-updated app.
 */
class Updater {
    private static final String DEFAULT_OWNER = "wildampharos9000-create";
    private static final String DEFAULT_REPO = "qbank";
    private static final String DEFAULT_BRANCH = "main";

    private final MainActivity act;
    private final SharedPreferences sp;
    private final File root, current;
    private final AtomicBoolean busy = new AtomicBoolean(false);
    private volatile Map<String, String> overrides = new HashMap<>();   // rel path -> sha
    private Map<String, String> bundled;                                // rel path -> sha
    private String bundledVersion = "";
    private String loadedVersion = "";   // version the page was started with

    Updater(MainActivity act) {
        this.act = act;
        this.sp = act.prefs();
        this.root = new File(act.getFilesDir(), "ota");
        this.current = new File(root, "current");
        readBundled();
        loadOverrides();
    }

    // ---------------- configuration ----------------
    String owner() { return sp.getString("owner", DEFAULT_OWNER); }
    String repo() { return sp.getString("repo", DEFAULT_REPO); }
    String branch() { return sp.getString("branch", DEFAULT_BRANCH); }
    String token() { return sp.getString("token", ""); }

    void setConfig(String owner, String repo, String branch, String token) {
        SharedPreferences.Editor e = sp.edit();
        if (owner != null && !owner.trim().isEmpty()) e.putString("owner", owner.trim());
        if (repo != null && !repo.trim().isEmpty()) e.putString("repo", repo.trim());
        if (branch != null && !branch.trim().isEmpty()) e.putString("branch", branch.trim());
        if (token != null) e.putString("token", token.trim());
        e.apply();
    }

    // ---------------- state ----------------
    String installedVersion() { return overrides.isEmpty() && !new File(current, "manifest.json").exists() ? "" : sp.getString("otaVersion", ""); }

    String activeVersion() {
        String v = installedVersion();
        return v.compareTo(bundledVersion) > 0 ? v : bundledVersion;
    }

    JSONObject info() {
        JSONObject o = new JSONObject();
        try {
            o.put("shell", MainActivity.SHELL_VERSION);
            o.put("owner", owner());
            o.put("repo", repo());
            o.put("branch", branch());
            o.put("hasToken", !token().isEmpty());
            o.put("bundledVersion", bundledVersion);
            o.put("installedVersion", installedVersion());
            o.put("loadedVersion", loadedVersion);
            o.put("restartNeeded", !activeVersion().equals(loadedVersion));
            o.put("busy", busy.get());
            o.put("lastCheck", sp.getLong("lastCheck", 0));
            o.put("lastResult", sp.getString("lastResult", ""));
            o.put("notes", sp.getString("otaNotes", ""));
        } catch (Exception ignored) { }
        return o;
    }

    /** The file to serve for www/rel, or null to serve the built-in asset. */
    File overrideFile(String rel) {
        if (!overrides.containsKey(rel)) return null;
        File f = new File(current, "www/" + rel);
        return f.isFile() ? f : null;
    }

    // ---------------- start-up watchdog ----------------
    void onLaunch() {
        // A newer APK replaces an older downloaded update.
        String inst = installedVersion();
        if (!inst.isEmpty() && inst.compareTo(bundledVersion) <= 0) clearInstalled();
        inst = installedVersion();
        if (!inst.isEmpty()) {
            String pending = sp.getString("pendingBoot", "");
            int fails = sp.getInt("bootFails", 0);
            if (inst.equals(pending)) fails++;
            if (fails >= 2) {
                clearInstalled();
                sp.edit().putString("lastResult", "The update " + inst + " did not start; the built-in version is in use.").apply();
                act.toast("The last update did not start, so QBank went back to the built-in version.");
                fails = 0;
            } else {
                sp.edit().putString("pendingBoot", inst).putInt("bootFails", fails).apply();
            }
        }
        loadedVersion = activeVersion();
    }

    /** Called before the page is (re)loaded: remember which version it starts with. */
    void beforeLoad() {
        loadedVersion = activeVersion();
        String inst = installedVersion();
        if (!inst.isEmpty()) sp.edit().putString("pendingBoot", inst).apply();
    }

    void bootOk() { sp.edit().putString("pendingBoot", "").putInt("bootFails", 0).apply(); }

    void clearInstalled() {
        deleteTree(current);
        overrides = new HashMap<>();
        sp.edit().putString("otaVersion", "").putString("pendingBoot", "").putInt("bootFails", 0).apply();
    }

    // ---------------- checking ----------------
    void scheduleBackgroundCheck() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try { Thread.sleep(4000); } catch (InterruptedException ignored) { }
                check(false);
            }
        }).start();
    }

    void checkAsync(final boolean manual) {
        new Thread(new Runnable() {
            @Override
            public void run() { check(manual); }
        }).start();
    }

    private void status(String state, String msg, int done, int total) {
        try {
            JSONObject o = info();
            o.put("state", state);
            o.put("message", msg);
            o.put("done", done);
            o.put("total", total);
            act.notifyPage(o);
        } catch (Exception ignored) { }
    }

    private void check(boolean manual) {
        if (!busy.compareAndSet(false, true)) return;
        try {
            if (token().isEmpty() && !manual) return;   // a private repository needs the token
            status("checking", "Checking for updates…", 0, 0);
            JSONObject man = new JSONObject(new String(get("app/manifest.json"), StandardCharsets.UTF_8));
            String ver = man.optString("version", "");
            sp.edit().putLong("lastCheck", System.currentTimeMillis()).apply();
            if (ver.isEmpty() || ver.compareTo(activeVersion()) <= 0) {
                finish("uptodate", "QBank is up to date (" + activeVersion() + ").");
                return;
            }
            if (man.optInt("minShell", 1) > MainActivity.SHELL_VERSION) {
                finish("needsApk", "Update " + ver + " needs a new APK. Install the latest QBank.apk.");
                return;
            }
            install(man, ver);
        } catch (Exception e) {
            String m = e.getMessage() == null ? e.toString() : e.getMessage();
            finish("error", "Update check failed: " + m);
        } finally {
            busy.set(false);
        }
    }

    private void finish(String state, String msg) {
        sp.edit().putString("lastResult", msg).apply();
        status(state, msg, 0, 0);
    }

    private void install(JSONObject man, String ver) throws Exception {
        JSONObject files = man.getJSONObject("files");
        File stage = new File(root, "stage");
        deleteTree(stage);
        if (!new File(stage, "www").mkdirs()) throw new Exception("cannot write to app storage");

        // what has to be fetched: everything that differs from the APK's copy
        Map<String, String> want = new HashMap<>();
        Iterator<String> it = files.keys();
        while (it.hasNext()) {
            String rel = it.next();
            String sha = files.getJSONObject(rel).getString("sha");
            if (!sha.equals(bundled.get(rel))) want.put(rel, sha);
        }
        int total = want.size(), done = 0;
        for (Map.Entry<String, String> e : want.entrySet()) {
            String rel = e.getKey(), sha = e.getValue();
            File dst = new File(stage, "www/" + rel);
            File parent = dst.getParentFile();
            if (parent != null) parent.mkdirs();
            if (sha.equals(overrides.get(rel))) {
                copy(new File(current, "www/" + rel), dst);
            } else {
                byte[] data = get("app/www/" + rel);
                if (!sha.equals(sha1(data))) throw new Exception("damaged download: " + rel);
                try (OutputStream os = new FileOutputStream(dst)) { os.write(data); }
            }
            done++;
            status("downloading", "Downloading update " + ver + "…", done, total);
        }
        JSONArray list = new JSONArray();
        for (String rel : want.keySet()) list.put(rel);
        man.put("overrides", list);
        try (OutputStream os = new FileOutputStream(new File(stage, "manifest.json"))) {
            os.write(man.toString().getBytes(StandardCharsets.UTF_8));
        }
        // swap in one step
        File old = new File(root, "old");
        deleteTree(old);
        if (current.exists() && !current.renameTo(old)) throw new Exception("cannot replace the previous update");
        if (!stage.renameTo(current)) {
            old.renameTo(current);
            throw new Exception("cannot install the update");
        }
        deleteTree(old);
        sp.edit().putString("otaVersion", ver).putString("otaNotes", man.optString("notes", ""))
                .putString("pendingBoot", "").putInt("bootFails", 0).apply();
        loadOverrides();
        String msg = "Update " + ver + " is ready" + (total == 0 ? "" : " (" + total + " files)") + ". Restart QBank to use it.";
        sp.edit().putString("lastResult", msg).apply();
        status("ready", msg, total, total);
    }

    // ---------------- helpers ----------------
    private byte[] get(String path) throws Exception {
        StringBuilder enc = new StringBuilder();
        for (String seg : path.split("/")) {
            if (enc.length() > 0) enc.append('/');
            enc.append(Uri.encode(seg));
        }
        URL url = new URL("https://api.github.com/repos/" + owner() + "/" + repo() + "/contents/" + enc
                + "?ref=" + Uri.encode(branch()));
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setConnectTimeout(15000);
        c.setReadTimeout(90000);
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty("Accept", "application/vnd.github.raw");
        c.setRequestProperty("User-Agent", "QBank-Android");
        c.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
        if (!token().isEmpty()) c.setRequestProperty("Authorization", "Bearer " + token());
        int code = c.getResponseCode();
        if (code == 401) throw new Exception("the access token was refused (401)");
        if (code == 404) throw new Exception("nothing published yet, or the token cannot see " + owner() + "/" + repo() + " (404)");
        if (code == 403) throw new Exception("GitHub refused the request (403); check the token's permissions");
        if (code != 200) throw new Exception("GitHub answered HTTP " + code);
        try (InputStream in = c.getInputStream()) { return readAll(in); }
        finally { c.disconnect(); }
    }

    private static byte[] readAll(InputStream in) throws Exception {
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] buf = new byte[65536];
        int n;
        while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
        return bo.toByteArray();
    }

    static String sha1(byte[] data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] d = md.digest(data);
        StringBuilder sb = new StringBuilder();
        for (byte b : d) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    private static void copy(File src, File dst) throws Exception {
        try (InputStream in = new FileInputStream(src); OutputStream os = new FileOutputStream(dst)) {
            byte[] buf = new byte[65536];
            int n;
            while ((n = in.read(buf)) > 0) os.write(buf, 0, n);
        }
    }

    private static void deleteTree(File f) {
        if (f == null || !f.exists()) return;
        File[] kids = f.listFiles();
        if (kids != null) for (File k : kids) deleteTree(k);
        f.delete();
    }

    private void readBundled() {
        bundled = new HashMap<>();
        try (InputStream in = act.getAssets().open("www/manifest.json")) {
            JSONObject m = new JSONObject(new String(readAll(in), StandardCharsets.UTF_8));
            bundledVersion = m.optString("version", "");
            JSONObject files = m.getJSONObject("files");
            Iterator<String> it = files.keys();
            while (it.hasNext()) {
                String k = it.next();
                bundled.put(k, files.getJSONObject(k).getString("sha"));
            }
        } catch (Exception e) {
            bundledVersion = "";   // an APK built before updates existed: download everything
        }
    }

    private void loadOverrides() {
        Map<String, String> m = new HashMap<>();
        try (InputStream in = new FileInputStream(new File(current, "manifest.json"))) {
            JSONObject man = new JSONObject(new String(readAll(in), StandardCharsets.UTF_8));
            JSONObject files = man.getJSONObject("files");
            JSONArray list = man.getJSONArray("overrides");
            for (int i = 0; i < list.length(); i++) {
                String rel = list.getString(i);
                m.put(rel, files.getJSONObject(rel).getString("sha"));
            }
        } catch (Exception ignored) { }
        overrides = m;
    }
}
