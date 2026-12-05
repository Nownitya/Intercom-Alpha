package org.nowni.intercom_alpha

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration
import org.nowni.intercom_alpha.di.sharedUiModule
import org.nowni.intercom_alpha.navigation.AppNavGraph

@Composable
fun SharedIntercomAlphaApp() {
    Surface {
        AppNavGraph()
    }
}

/**
 * Backward-compatible entrypoint.
 */
@Composable
fun App(theme: @Composable (@Composable () -> Unit) -> Unit = { MaterialTheme(content = it) }) {
    KoinApplication(configuration = koinConfiguration { modules(sharedUiModule) }) {
        theme { SharedIntercomAlphaApp() }
    }
}
