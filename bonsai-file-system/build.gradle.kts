plugins {
    `bonsai-multiplatform-lib`
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":bonsai-core"))
            api(libs.okio)
            implementation(libs.kotlinx.serialization.json)
            implementation(compose.foundation)
            implementation(compose.ui)
            implementation(compose.materialIconsExtended)
        }
    }
}
