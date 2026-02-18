package com.zheludock.kmpapp.webview

import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.StateFlow

expect class WebViewController() {
    val title: StateFlow<String>

    @Composable
    fun WebViewContent(modifier: androidx.compose.ui.Modifier)
    val isLoading: StateFlow<Boolean>
    val progress: StateFlow<Int>
    val url: StateFlow<String>

    fun loadUrl(url: String)
    fun goBack()
    fun goForward()
    fun reload()

    fun canGoBack(): Boolean
    fun canGoForward(): Boolean
}