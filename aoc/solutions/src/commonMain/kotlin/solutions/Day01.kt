package solutions

import util.collection.product

class Day01(input: String): Day(input) {

    val ids = input.lines().map { it.toInt() }

    override val part1Expected = 186276
    override fun part1() {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .take(3)
            .product()
    }

    override val part2Expected = 193050
    override fun part2() {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .takeLast(3)
            .product()
    }

}