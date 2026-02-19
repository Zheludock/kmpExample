package com.zheludock.kmpapp.viewmodel

import com.zheludock.kmpapp.webview.WebViewController
import kotlinx.coroutines.flow.StateFlow

class WebViewViewModel(initialUrl: String) {

    private val controller = WebViewController()

    val title: StateFlow<String> = controller.title
    val isLoading: StateFlow<Boolean> = controller.isLoading
    val progress: StateFlow<Int> = controller.progress
    val url: StateFlow<String> = controller.url

    init {
        controller.loadUrl(initialUrl)
    }

    fun loadUrl(url: String) {
        controller.loadUrl(url)
    }

    fun goBack() {
        controller.goBack()
    }

    fun goForward() {
        controller.goForward()
    }

    fun reload() {
        controller.reload()
    }

    fun canGoBack(): Boolean = controller.canGoBack()
    fun canGoForward(): Boolean = controller.canGoForward()

    fun getController(): WebViewController = controller
}
