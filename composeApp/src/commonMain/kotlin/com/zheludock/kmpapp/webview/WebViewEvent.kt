package com.zheludock.kmpapp.webview

sealed class WebViewEvent {
    data class PageStarted(val url: String) : WebViewEvent()
    data class PageFinished(val url: String) : WebViewEvent()
    data class ProgressChanged(val progress: Int) : WebViewEvent()
    data class TitleReceived(val title: String) : WebViewEvent()
    data class Error(val error: String) : WebViewEvent()
}