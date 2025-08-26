import org.gradle.nativeplatform.platform.internal.DefaultNativePlatform

plugins {
    id("buildsrc.convention.kotlin-multiplatform")
}

kotlin {
    sourceSets {
        val jvmDemo by getting {
            dependencies {}
        }

    }
}