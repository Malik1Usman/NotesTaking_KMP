package com.example.smartnotes.core.platform

import androidx.compose.runtime.Composable
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication

@Composable
actual fun rememberShareAction(): (String) -> Unit {
    return { text ->
        val controller = UIActivityViewController(
            activityItems = listOf(text),
            applicationActivities = null
        )
        val rootController = UIApplication.sharedApplication.keyWindow?.rootViewController
        rootController?.presentViewController(controller, animated = true, completion = null)
    }
}
