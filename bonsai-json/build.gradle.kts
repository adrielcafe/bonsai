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
            implementation(libs.kotlinx.serialization.json)
            compileOnly(compose.foundation)
            compileOnly(compose.ui)
        }
    }
}
