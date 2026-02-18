package com.zheludock.kmpapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zheludock.kmpapp.deeplink.DeepLinkHandler
import com.zheludock.kmpapp.ui.WebViewScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        handleIntent(intent)

        setContent {
            WebViewScreen(initialUrl = "https://kotlinlang.org")
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val data: Uri? = intent?.data
        data?.toString()?.let { url ->
            val payload = DeepLinkHandler().parse(url)
        }
    }
}