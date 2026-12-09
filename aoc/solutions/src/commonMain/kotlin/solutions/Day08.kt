package solutions

import util.algo.isqrt

class Day08(input: String): Day(input) {

    val params = input.lines().let {
        Triple(
            it.first().substringAfter(' '),
            it[1].split(": ")[1].toLong(),
            it[2].split(": ")[1].toInt(),
        )
    }

    override val part1Expected = "dceacbed"
    override fun part1() = params.first.generate(params.second, params.third)

    override val part2Expected = "edebcaac"
    override fun part2() = params.first.generate(params.second + 100_000_000_000_000, params.third)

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