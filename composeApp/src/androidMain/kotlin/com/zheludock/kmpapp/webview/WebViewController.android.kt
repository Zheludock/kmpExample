package com.zheludock.kmpapp.webview

import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

actual class WebViewController actual constructor() {
    private var webView: WebView? = null

    private val _title = MutableStateFlow("")
    actual val title = _title.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    actual val isLoading = _isLoading.asStateFlow()

    private val _progress = MutableStateFlow(0)
    actual val progress = _progress.asStateFlow()

    private val _url = MutableStateFlow("")
    actual val url = _url.asStateFlow()

    @Composable
    actual fun WebViewContent(modifier: androidx.compose.ui.Modifier) {
        AndroidView(
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    webViewClient = object : WebViewClient() {
                        override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                            _isLoading.value = true
                            _url.value = url ?: ""
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            _isLoading.value = false
                            _title.value = view?.title ?: ""
                        }
                    }
                    webChromeClient = object : WebChromeClient() {
                        override fun onProgressChanged(view: WebView?, newProgress: Int) {
                            _progress.value = newProgress
                        }
                    }
                    webView = this
                }
            },
            modifier = modifier,
            onRelease = {
                webView = null
            }
        )
    }

    actual fun loadUrl(url: String) {
        webView?.loadUrl(url)
    }

    actual fun goBack() { webView?.goBack() }
    actual fun goForward() { webView?.goForward() }
    actual fun reload() { webView?.reload() }
    actual fun canGoBack(): Boolean = webView?.canGoBack() ?: false
    actual fun canGoForward(): Boolean = webView?.canGoForward() ?: false
}