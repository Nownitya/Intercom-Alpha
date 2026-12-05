import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":app:sharedUI"))

            implementation(libs.compose.ui)
            implementation(libs.compose.material3)
        }
    }
}

// Website is a landing page only - not a full app
// Main targets: Android (app:androidApp) and iOS (app:iosApp)
