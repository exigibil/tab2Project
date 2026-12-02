package com.familyhub;

import android.service.dreams.DreamService;
import android.webkit.WebView;

/** Interactive Ambient Mode: Android starts this when idle/charging. Touches reach the hub. */
public class HubDream extends DreamService {
    private WebView web;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(true);   // taps go to the page instead of closing the dream
        setFullscreen(true);
        setScreenBright(true);
        web = Hub.create(this, new Hub.Exit() { public void run() { finish(); } }); // "Exit to Tablet"
        setContentView(web);
    }

    @Override
    public void onDetachedFromWindow() {
        if (web != null) { web.destroy(); web = null; }
        super.onDetachedFromWindow();
    }
}
