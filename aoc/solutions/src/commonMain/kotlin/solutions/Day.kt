package solutions

sealed class Day(
    val input: String
) {

    abstract fun part1(): Any?
    abstract fun part2(): Any?

    open val part1Expected: Any? = null
    open val part2Expected: Any? = null

}