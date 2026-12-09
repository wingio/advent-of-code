plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    linuxX64()
    mingwX64()
}

dependencies {
    commonMainImplementation(project(":aoc:utils"))
}