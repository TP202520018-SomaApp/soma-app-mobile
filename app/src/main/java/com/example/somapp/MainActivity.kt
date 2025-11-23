package com.example.somapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<View>(R.id.main)   // <--- el contenedor raíz
        webView = findViewById(R.id.webview)

        // --- WebView Settings ---
        val settings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true
        settings.allowFileAccess = true
        settings.allowContentAccess = true

        // ---------- EVITAR QUE LA PÁGINA ESCALE ----------
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = false
        settings.setSupportZoom(false)
        settings.builtInZoomControls = false
        settings.displayZoomControls = false
        settings.textZoom = 100
        settings.defaultZoom = WebSettings.ZoomDensity.MEDIUM

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()

        // URL
        webView.loadUrl("https://somapp.tarket.com.pe")

        // ---------- MARGEN INFERIOR REAL (Samsung) ----------
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.navigationBars())

            // Solo margen inferior
            view.setPadding(
                0,
                0,
                0,
                bars.bottom   // <---- ESTO ARREGLA TODO SIN MOVER EL WEBVIEW
            )

            insets
        }

        // ---------- Predictive Back ----------
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }
}