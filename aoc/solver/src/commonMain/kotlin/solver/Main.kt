package solver

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.terminal
import com.github.ajalt.clikt.parameters.options.convert
import com.github.ajalt.clikt.parameters.options.default
import com.github.ajalt.clikt.parameters.options.help
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required
import com.github.ajalt.clikt.parameters.types.int
import kotlinx.io.IOException
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readString
import solutions.*

val Days = listOf(
    ::Day01,
    ::Day02,
    ::Day03,
    ::Day04,
    ::Day05,
    ::Day06,
    ::Day07,
    ::Day08,
    ::Day09,
    ::Day10
)

fun main(args: Array<String>) {
    Main().main(args)
}

class Main : CliktCommand("aoc") {

    val day by option("--day", "-d", metavar = "day").int()
        .help("The Advent of Code day to solve")
        .convert {
            if (it - 1 !in Days.indices) fail("No solution found for day $it") else it
        }
        .required()

    val inputPath by option("--input", "-i", metavar = "path")
        .help("Path to a text file used for puzzle input")
        .convert {
            runCatching { SystemFileSystem.resolve(Path(it)) }
                .getOrNull() ?: fail("Could not resolve file at \"$it\"")
        }
        .required()

    val warmups by option("--warmups", "-w")
        .help("Number of times to run each part before collecting the result")
        .int().default(0)

    val samples by option("--samples", "-s")
        .help("Number of times to run each part, used to find the average solution time")
        .int().default(1)

    override fun run() {
        try {
            terminal.cursor.hide(showOnExit = true)
            val input = SystemFileSystem.source(inputPath)
                .buffered()
                .readString()

            Runner(terminal, warmups, samples).run(Days[day - 1](input), day)
        } catch (_: IOException) {
            return println("Error: Input path is directory")
        }
    }

}