package solver

import com.github.ajalt.mordant.rendering.TextColors.*
import com.github.ajalt.mordant.rendering.TextStyles.bold
import com.github.ajalt.mordant.rendering.TextStyles.dim
import com.github.ajalt.mordant.terminal.Terminal
import com.github.ajalt.mordant.widgets.Spinner
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import solutions.Day
import solver.util.measureWithWarmup
import kotlin.time.Duration.Companion.milliseconds

class Runner(
    val term: Terminal,
    val warmups: Int,
    val samples: Int
) {

    fun run(day: Day, dayNum: Int) {
        printTitle(dayNum)

        runPart(1, day.part1Expected, day::part1)
        runPart(2, day.part2Expected, day::part2)
    }

    private fun <T> runPart(num: Int, expected: T?, part: () -> T) {
        buildString {
            append(white("-+{[ "))
            append(bold(green("Part $num")))
            append(white(" ]}=====================================================+-"))
        }.let(term::println)

        val spinnerJob = spinner()

        measureWithWarmup(part, warmups, samples).let { (result, time) ->
            spinnerJob.cancel()
            term.cursor.move { startOfLine() }

            val status = if (expected != null) {
                if (result == expected) green(" ✓") else red(" ✗")
            } else ""

            term.println(bold("Result: ") + blue(result.toString()) + status)
            if (expected != null) term.println(bold("Expected: " + dim(expected.toString())))
            term.println(bold("Average time: ") + dim(time.toString()))
            term.println()
        }
    }

    private fun printTitle(dayNum: Int) {
        val topDecor = "-+-=========================+-+"
        val title = bold("${green("Advent")} ${red("of")} ${green("Code")} ${red("2026")}")
        val day = "Day ${dayNum.toString().padStart(2, '0')}"
        val bottom = dim("-+-------===================================================-------+-")

        term.println("${dim(topDecor + "{[")} ${yellow("*")} ${dim("]}" + topDecor.reversed())}")
        term.println("${" ".repeat(24)} $title")
        term.println("${" ".repeat(30)} $day")
        term.println(bottom)
        term.println()
    }

    private fun spinner(): Job {
        val spinner = Spinner.Dots()

        return CoroutineScope(Dispatchers.Default).launch {
            while (true) {
                spinner.advanceTick()
                term.print(spinner)
                term.print(dim(" Solving..."))
                term.cursor.move { startOfLine() }
                delay(100.milliseconds)
            }
        }
    }

}