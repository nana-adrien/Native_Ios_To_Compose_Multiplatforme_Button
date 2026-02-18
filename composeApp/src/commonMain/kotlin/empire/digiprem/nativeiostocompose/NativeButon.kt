package empire.digiprem.nativeiostocompose

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun NativeButon(
    modifier: Modifier= Modifier,
    onClick: () -> Unit
)