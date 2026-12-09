package solutions

fun String.minInstructions(): Int {
    for (l in 1..length) {
        var possible = true

        for (rem in 0..<l) {
            var found: Char? = null
            var i = rem

            while (i < length) {
                val char = this[i]
                if (char != '?') {
                    if (found != null && found != char) { possible = false; break }
                    found = char
                }
                i += l
            }
            if (!possible) break
        }
        if (possible) return l
    }
    return length
}

class Day04(input: String): Day(input) {

    val lines = input.lines()

    override val part1Expected = 16
    override fun part1() = lines.sumOf { it.minInstructions() }

    override val part2Expected = 29
    override fun part2() = lines.joinToString("").minInstructions()

}