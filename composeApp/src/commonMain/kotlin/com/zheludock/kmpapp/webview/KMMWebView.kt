package com.zheludock.kmpapp.webview

interface KMMWebView {
    fun loadUrl(url: String)
    fun loadHtml(html: String, baseUrl: String = "")
    fun goBack()
    fun goForward()
    fun reload()
    fun canGoBack(): Boolean
    fun canGoForward(): Boolean
    fun destroy()
}