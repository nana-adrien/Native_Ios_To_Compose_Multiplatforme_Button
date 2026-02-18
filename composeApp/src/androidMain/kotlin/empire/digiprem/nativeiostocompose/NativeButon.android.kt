package empire.digiprem.nativeiostocompose

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
actual fun NativeButon(modifier: Modifier, onClick: () -> Unit) {
   Button(
       onClick = onClick,
       modifier = modifier,
   ){
        Text(text = "Android Button")
    }
}