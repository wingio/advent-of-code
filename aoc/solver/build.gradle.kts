import java.time.LocalDateTime

plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    val day = LocalDateTime.now().dayOfMonth
    val input = rootProject.file("inputs/Day${day.toString().padStart(2, '0')}.example.txt")

    listOf(
        linuxX64(),
        mingwX64()
    ).forEach {
        it.binaries {
            executable("aoc") {
                entryPoint = "solver.main"
                runTaskProvider?.get()?.setArgs(listOf("-d", day, "-i", input.absolutePath))
            }
        }
    }
}

dependencies {
    commonMainImplementation(libs.clikt)
    commonMainImplementation(libs.kotlinx.io)
    commonMainImplementation(libs.kotlinx.coroutines)

    commonMainImplementation(project(":aoc:solutions"))
    commonMainImplementation(project(":aoc:utils"))
}