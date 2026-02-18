package com.zheludock.kmpapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.window.ComposeUIViewController
import com.zheludock.kmpapp.ui.WebViewScreen
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExportObjCClass
import kotlinx.cinterop.ObjCAction
import platform.UIKit.UIViewController
import platform.UIKit.addChildViewController
import platform.UIKit.didMoveToParentViewController

@OptIn(BetaInteropApi::class)
@Suppress("unused")
@ExportObjCClass
class MainViewController : UIViewController() {
    @ObjCAction
    override fun viewDidLoad() {
        super.viewDidLoad()

        val composeView = ComposeUIViewController {
            MaterialTheme {
                WebViewScreen(initialUrl = "https://kotlinlang.org")
            }
        }

        addChildViewController(composeView)
        view.addSubview(composeView.view)
        composeView.didMoveToParentViewController(this)
    }
}