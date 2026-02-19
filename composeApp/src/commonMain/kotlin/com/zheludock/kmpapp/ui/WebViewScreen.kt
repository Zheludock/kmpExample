package com.zheludock.kmpapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.zheludock.kmpapp.viewmodel.WebViewViewModel

@Composable
fun WebViewScreen(initialUrl: String) {
    val viewModel = remember(initialUrl) { WebViewViewModel(initialUrl) }

    val progress by viewModel.progress.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        if (isLoading && progress < 100) {
            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier.fillMaxWidth()
            )
        }
        viewModel.getController().WebViewContent(modifier = Modifier.weight(1f))

        Row {
            Button(
                onClick = { viewModel.goBack() },
                enabled = viewModel.canGoBack()
            ) {
                Text("Назад")
            }
            Button(onClick = { viewModel.reload() }) {
                Text("Обновить")
            }
        }
    }
}
