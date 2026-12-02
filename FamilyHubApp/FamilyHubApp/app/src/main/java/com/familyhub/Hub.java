package com.familyhub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.File;

/** Builds the WebView that shows the hub. Used by both the Activity and the Dream. */
public class Hub {
    public interface Exit { void run(); }

    public static class Bridge {
        private final Exit exit;
        Bridge(Exit e) { exit = e; }
        @JavascriptInterface
        public void exit() {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                public void run() { exit.run(); }
            });
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    public static WebView create(Context c, Exit exit) {
        WebView w = new WebView(c);
        WebSettings s = w.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);
        w.setBackgroundColor(0xFF0A121C);
        w.setWebViewClient(new WebViewClient());
        w.addJavascriptInterface(new Bridge(exit), "Android");
        // Prefer /sdcard/FamilyHub/index.html so you can update the file without rebuilding.
        File f = new File(Environment.getExternalStorageDirectory(), "FamilyHub/index.html");
        w.loadUrl(f.canRead() ? "file://" + f.getAbsolutePath() : "file:///android_asset/index.html");
        return w;
    }
}
