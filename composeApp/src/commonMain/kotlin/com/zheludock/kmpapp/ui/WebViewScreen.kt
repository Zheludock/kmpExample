package com.zheludock.kmpapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.zheludock.kmpapp.webview.WebViewController

@Composable
fun WebViewScreen(initialUrl: String) {
    val controller = remember { WebViewController() }
    val progress by controller.progress.collectAsState()
    val isLoading by controller.isLoading.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        if (isLoading && progress < 100) {
            LinearProgressIndicator(
                progress = progress / 100f,
                modifier = Modifier.fillMaxWidth()
            )
        }
        controller.WebViewContent(modifier = Modifier.weight(1f))

        Row {
            Button(onClick = { controller.goBack() }, enabled = controller.canGoBack()) {
                Text("Назад")
            }
            Button(onClick = { controller.reload() }) {
                Text("Обновить")
            }
        }
    }

    LaunchedEffect(initialUrl) {
        controller.loadUrl(initialUrl)
    }
}
