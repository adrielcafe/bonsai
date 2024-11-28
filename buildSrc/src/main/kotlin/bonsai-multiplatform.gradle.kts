import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    id("bonsai-base")
    id("com.android.library")
}

group = "io.github.vooft"
version = System.getenv("TAG") ?: "1.0-SNAPSHOT"

kotlin {
    androidTarget {
        publishLibraryVariants("release")
    }

    jvm()

    js {
        browser {
            webpackTask {
                mainOutputFileName = "mylib.js"
            }
        }
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

//    listOf(
//        iosX64(),
//        iosArm64(),
//        iosSimulatorArm64()
//    ).forEach {
//        it.binaries.framework {
//            baseName = "mylib"
//            isStatic = true
//        }
//    }

    sourceSets {
        commonMain.dependencies {
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }

    }
}

//android {
//    namespace = "my.company.name"
//    compileSdk = 35
//
//    defaultConfig {
//        minSdk = 21
//    }
//}
