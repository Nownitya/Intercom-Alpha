package org.nowni.intercom_alpha

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
internal fun IntercomAlphaApp() {
    MaterialExpressiveTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.Black) {
            Box(Modifier.safeDrawingPadding()) {
                SharedIntercomAlphaApp()
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App { content -> MaterialExpressiveTheme(content = content) }
}
