package com.reze.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;
    private static final String URL = "http://localhost:8080/";
    private static final String ERR =
        "<html><body style='background:#05030f;color:#e8e6ff;font-family:sans-serif;text-align:center;padding:40px'>"
        + "<h2 style='color:#00e5ff'>REZE AI</h2>"
        + "<p>REZE server chalu nahi hai.</p>"
        + "<p>Termux kholke REZE chalu karo, phir neeche dabao.</p>"
        + "<p><a style='color:#b388ff;font-size:20px' href='http://localhost:8080/'>Dobara koshish</a></p>"
        + "</body></html>";

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#05030f"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
                if (r.isForMainFrame()) {
                    v.loadDataWithBaseURL(null, ERR, "text/html", "utf-8", null);
                }
            }
        });
        setContentView(web);
        web.loadUrl(URL);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
