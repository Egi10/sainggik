package id.buaja.sainggik.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.UIViewController

@Composable
actual fun rememberShareText(): (String) -> Unit {
    return remember {
        { text ->
            val rootController = topMostViewController()
            if (rootController != null) {
                val activityViewController = UIActivityViewController(
                    activityItems = listOf(text),
                    applicationActivities = null,
                )
                rootController.presentViewController(
                    viewControllerToPresent = activityViewController,
                    animated = true,
                    completion = null,
                )
            }
        }
    }
}

private fun topMostViewController(): UIViewController? {
    var current = UIApplication.sharedApplication.keyWindow?.rootViewController
    while (current?.presentedViewController != null) {
        current = current.presentedViewController
    }
    return current
}
