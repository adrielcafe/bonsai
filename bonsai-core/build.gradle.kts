plugins {
    `bonsai-multiplatform-lib`
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            compileOnly(compose.runtime)
            compileOnly(compose.foundation)
            compileOnly(compose.ui)
            compileOnly(compose.materialIconsExtended)
            implementation(libs.kt.uuid.core)
        }
    }
}
