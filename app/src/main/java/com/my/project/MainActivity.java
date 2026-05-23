package com.my.project;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {

    private WebView webview1;
    private RequestNetwork internasional;
    private RequestNetwork.RequestListener _internasional_request_listener;

    private static final String LOAD_URL = "http://zalsex7privatly.panelkuy.my.id:2044/index.html";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        initialize(savedInstanceState);
        initializeLogic();
    }

    private void initialize(Bundle savedInstanceState) {
        webview1 = findViewById(R.id.webview1);

        WebSettings webSettings = webview1.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setSupportZoom(true);

        internasional = new RequestNetwork(this);

        webview1.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
            }
        });

        _internasional_request_listener = new RequestNetwork.RequestListener() {
            @Override
            public void onResponse(String tag, String response, java.util.HashMap<String, Object> responseHeaders) {
            }

            @Override
            public void onErrorResponse(String tag, String message) {
            }
        };
    }

    private void initializeLogic() {
        webview1.loadUrl(LOAD_URL);

        WebSettings webSettings = webview1.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);

        webview1.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);

                view.evaluateJavascript(
                        "(function() { return document.body.innerText; })();",
                        new ValueCallback<String>() {
                            @Override
                            public void onReceiveValue(String value) {
                                if (value != null) {
                                    String cleaned = value.replace("\"", "");
                                    if (cleaned.contains("OPLAN")) {
                                        SketchwareUtil.showMessage(
                                                getApplicationContext(),
                                                "Server ini OPLAN ");
                                    }
                                }
                            }
                        });
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) {
                    view.loadData(
                            "<html><body style='text-align:center; padding-top:50px; font-family:sans-serif;'>"
                                    + "<h2>Maaf, server offline</h2><p>Coba lagi nanti ya</p></body></html>",
                            "text/html; charset=UTF-8",
                            "UTF-8");
                }
            }

            @Override
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                if (request.isForMainFrame()) {
                    view.loadData(
                            "<html><body style='text-align:center; padding-top:50px; font-family:sans-serif;'>"
                                    + "<h2>Server not found</h2><p>Kode: " + errorResponse.getStatusCode() + "</p>"
                                    + "</body></html>",
                            "text/html; charset=UTF-8",
                            "UTF-8");
                }
            }
        });

        if (SketchwareUtil.isConnected(getApplicationContext())) {
            webview1.setVisibility(View.VISIBLE);
            webview1.loadUrl(LOAD_URL);
        } else {
            webview1.setVisibility(View.VISIBLE);
            webview1.loadData(
                    "<html><body style='text-align:center; padding-top:50px; font-family:sans-serif;'>"
                            + "<h2>Maaf, internet tidak tersedia</h2>"
                            + "<p>Silakan nyalakan data atau Wi-Fi Anda</p></body></html>",
                    "text/html; charset=UTF-8",
                    "UTF-8");
        }
    }

    @Override
    public void onBackPressed() {
        if (webview1.canGoBack()) {
            webview1.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
