package com.example.customwebview;

import android.webkit.WebView;
import android.webkit.JavascriptInterface;

public class WebViewFeatures {

    private WebView webView;

    public WebViewFeatures(WebView webView) {
        this.webView = webView;
        setupJavaScriptInterface();
    }

    private void setupJavaScriptInterface() {
        // Add JavaScript interface for bidirectional communication
        webView.addJavascriptInterface(new WebAppInterface(), "Android");
    }

    public class WebAppInterface {
        @JavascriptInterface
        public void showToast(String message) {
            // You can show toast messages from JavaScript
        }

        @JavascriptInterface
        public String getUserAgent() {
            return webView.getSettings().getUserAgentString();
        }
    }

    // Inject custom CSS
    public void injectCSS(String css) {
        String js = "javascript:(function() {" +
                "var parent = document.getElementsByTagName('head').item(0);" +
                "var style = document.createElement('style');" +
                "style.type = 'text/css';" +
                "style.innerHTML = '" + css + "';" +
                "parent.appendChild(style)" +
                "})()";
        webView.loadUrl(js);
    }

    // Inject custom JavaScript
    public void injectJavaScript(String js) {
        webView.loadUrl("javascript:" + js);
    }

    // Enable/disable JavaScript
    public void setJavaScriptEnabled(boolean enabled) {
        webView.getSettings().setJavaScriptEnabled(enabled);
    }

    // Set user agent
    public void setUserAgent(String userAgent) {
        webView.getSettings().setUserAgentString(userAgent);
    }
}