package com.hamimbhai.givdglory;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.Toast;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

public class MainActivity extends Activity {
    private WebView webView;
    private final Handler handler = new Handler();
    private int attempts = 0;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        webView = new WebView(this);
        setContentView(webView);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setDatabaseEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        if (!Python.isStarted()) Python.start(new AndroidPlatform(this));
        new Thread(() -> {
            try { Python.getInstance().getModule("android_server").callAttr("start_server"); }
            catch (Exception e) { runOnUiThread(() -> Toast.makeText(this, "Backend start error: " + e.getMessage(), Toast.LENGTH_LONG).show()); }
        }).start();
        handler.postDelayed(this::loadLocal, 1200);
    }
    private void loadLocal() {
        if (isFinishing()) return;
        if (attempts++ < 30) { webView.loadUrl("http://127.0.0.1:20000/"); handler.postDelayed(this::loadLocal, 1000); }
    }
    @Override public void onBackPressed() {
        if (webView.canGoBack()) webView.goBack(); else super.onBackPressed();
    }
}
