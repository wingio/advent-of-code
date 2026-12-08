package solver.solutions

import solver.day
import util.algo.isqrt

val Day08 = day(8) { input ->
    val (seed, start, length) = input.lines().let {
        Triple(
            it.first().substringAfter(' '),
            it[1].split(": ")[1].toInt(),
            it[2].split(": ")[1].toInt(),
        )
    }

    part1(expected = "dceacbed") { seed.generate(start.toLong(), length) }
    part2(expected = "edebcaac") { seed.generate(start + 100_000_000_000_000, length) }
}

private fun String.generate(start: Long, length: Int): String = CharArray(length) { offset ->
    var i = start + offset - 1
    while (i >= this.length) {
        val dist = i - this.length
        val stepIdx = (isqrt(1 + 8 * dist) - 1) / 2
        val stepStart = stepIdx * (stepIdx + 1) / 2 // https://en.wikipedia.org/wiki/Triangular_number

        i = 2 * stepIdx - (dist - stepStart)
    }
    get(i.toInt())
}.concatToString()