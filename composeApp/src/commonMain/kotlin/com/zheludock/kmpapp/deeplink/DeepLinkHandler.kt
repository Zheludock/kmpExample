package com.zheludock.kmpapp.deeplink

class DeepLinkHandler {
    fun parse(url: String): DeepLinkPayload? {
        return when {
            url.contains("profile") -> {
                val id = url.substringAfter("profile/").substringBefore("/")
                DeepLinkPayload(Screen.Profile, id)
            }
            url.contains("settings") -> DeepLinkPayload(Screen.Settings)
            else -> null
        }
    }
}