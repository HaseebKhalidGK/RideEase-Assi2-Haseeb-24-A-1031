package com.example.haseeb24_a_1031githubver1assi2;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class BrowserActivity extends AppCompatActivity {

    private WebView webView;
    private EditText etUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browser);

        etUrl = findViewById(R.id.etUrl);
        Button btnGo = findViewById(R.id.btnGo);
        webView = findViewById(R.id.webView);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnForward = findViewById(R.id.btnForward);
        Button btnReload = findViewById(R.id.btnReload);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());

        // Default URL load
        String defaultUrl = "https://www.google.com";
        etUrl.setText(defaultUrl);
        webView.loadUrl(defaultUrl);

        btnGo.setOnClickListener(v -> {
            String urlInput = etUrl.getText().toString().trim();
            if (!urlInput.startsWith("http://") && !urlInput.startsWith("https://")) {
                urlInput = "https://" + urlInput;
            }
            webView.loadUrl(urlInput);
        });

        btnBack.setOnClickListener(v -> {
            if (webView.canGoBack()) {
                webView.goBack();
            }
        });

        btnForward.setOnClickListener(v -> {
            if (webView.canGoForward()) {
                webView.goForward();
            }
        });

        btnReload.setOnClickListener(v -> webView.reload());

        // Modern OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    finish();
                }
            }
        });
    }
}
