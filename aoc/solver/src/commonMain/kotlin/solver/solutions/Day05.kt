package solver.solutions

import solver.day
import util.number.toOct

val Day05 = day(5) { input ->
    val buttons = input.split(" ")

    part1(expected = 4268) {
        buttons.flatMap { btn1 -> buttons.flatMap { btn2 -> buttons.map { btn3 -> listOf(btn1, btn2, btn3) } } }
            .flatMap { btns ->
                btns.fold(listOf(0)) { acc, btn -> acc + btn.press(acc.last()) }
            }.toSet().sum()
    }

    part2(expected = 35332647) {
        var seen = hashSetOf<Int>()
        fun search(value: Int) {
            if (value > 9999 || !seen.add(value)) return
            buttons.forEach { btn -> search(btn.press(value)) }
        }

        search(0).let { seen.sum() }
    }
}

fun String.press(value: Int) = when {
    this == "[oct]" -> value.toOct()
    this == "[bksp]" -> value / 10
    length == 6 -> value.toString().replace(this[1], this[4]).toInt() // [A->B]
    length == 3 -> value * 10 + (this[1] - '0') // [A]
    this[1] == '*' -> value * (this[2] - '0')   // [*A]
    this[1] == '/' -> value / (this[2] - '0')   // [/A]
    else -> error("Invalid button somehow :(")
}