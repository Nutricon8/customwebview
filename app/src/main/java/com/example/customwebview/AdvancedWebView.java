package com.example.customwebview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

public class AdvancedWebView extends WebView {

    public AdvancedWebView(Context context) {
        super(context);
        initialize();
    }

    public AdvancedWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initialize();
    }

    public AdvancedWebView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        initialize();
    }

    private void initialize() {
        // Additional initialization if needed
    }

    // Add custom methods here
    public void clearAllData() {
        clearCache(true);
        clearFormData();
        clearHistory();
        clearMatches();
    }

    public String getPageTitle() {
        return getTitle();
    }

    public String getCurrentUrl() {
        return getUrl();
    }
}