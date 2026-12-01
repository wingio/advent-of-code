plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
}

group = "xyz.wingio"
version = "2026"

allprojects {
    repositories {
        mavenCentral()
    }
}