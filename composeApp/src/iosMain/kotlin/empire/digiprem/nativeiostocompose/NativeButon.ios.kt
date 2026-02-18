package empire.digiprem.nativeiostocompose

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import androidx.compose.ui.interop.UIKitViewController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitViewController
import kotlinx.cinterop.ExperimentalForeignApi

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun NativeButon(modifier: Modifier, onClick: () -> Unit) {
    val factory = LocalNativeViewFactory.current
    UIKitViewController(
        factory = {
            factory.createButtonView(label = "IOS Button", onClick = onClick)
        },
        modifier = modifier
            .width(300.dp)
            .height(40.dp),
    )
}