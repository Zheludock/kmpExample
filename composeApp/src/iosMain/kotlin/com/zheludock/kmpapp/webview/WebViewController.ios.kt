package com.zheludock.kmpapp.webview

import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.COpaquePointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCSignatureOverride
import kotlinx.cinterop.readValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import platform.CoreGraphics.CGRectZero
import platform.Foundation.NSKeyValueObservingOptionNew
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest
import platform.Foundation.addObserver
import platform.Foundation.removeObserver
import platform.WebKit.WKNavigation
import platform.WebKit.WKNavigationDelegateProtocol
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration
import platform.darwin.NSObject

actual class WebViewController actual constructor() {
    internal var webView: WKWebView? = null

    private val _title = MutableStateFlow("")
    actual val title = _title.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    actual val isLoading = _isLoading.asStateFlow()

    private val _progress = MutableStateFlow(0)
    actual val progress = _progress.asStateFlow()

    private val _url = MutableStateFlow("")
    actual val url = _url.asStateFlow()

    private val navigationDelegate = object : NSObject(), WKNavigationDelegateProtocol {
        @ObjCSignatureOverride
        override fun webView(webView: WKWebView, didStartProvisionalNavigation: WKNavigation?) {
            _isLoading.value = true
        }

        @ObjCSignatureOverride
        override fun webView(webView: WKWebView, didFinishNavigation: WKNavigation?) {
            _isLoading.value = false
            _url.value = webView.URL?.absoluteString ?: ""
            _title.value = webView.title ?: ""
        }
    }

    @OptIn(ExperimentalForeignApi::class)
    private val observer = object : NSObject() {
        fun observeValueForKeyPath(keyPath: String?, ofObject: Any?, change: Map<Any?, *>?, context: COpaquePointer?) {
            if (keyPath == "estimatedProgress") {
                _progress.value = ((webView?.estimatedProgress ?: 0.0) * 100).toInt()
            }
        }
    }

    @OptIn(ExperimentalForeignApi::class)
    @Composable
    actual fun WebViewContent(modifier: androidx.compose.ui.Modifier) {
        UIKitView(
            factory = {
                val wv = WKWebView(frame = CGRectZero.readValue(), configuration = WKWebViewConfiguration())
                wv.navigationDelegate = navigationDelegate
                wv.addObserver(observer, "estimatedProgress", NSKeyValueObservingOptionNew, null)
                webView = wv
                wv
            },
            modifier = modifier,
            onRelease = {
                it.removeObserver(observer, "estimatedProgress")
                it.navigationDelegate = null
                webView = null
            }
        )
    }

    actual fun loadUrl(url: String) {
        val request = NSURLRequest(NSURL(string = url))
        webView?.loadRequest(request)
    }

    actual fun goBack() { webView?.goBack() }
    actual fun goForward() { webView?.goForward() }
    actual fun reload() { webView?.reload() }
    actual fun canGoBack(): Boolean = webView?.canGoBack ?: false
    actual fun canGoForward(): Boolean = webView?.canGoForward ?: false
}