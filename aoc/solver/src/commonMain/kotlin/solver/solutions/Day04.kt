package solver.solutions

import solver.day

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

val Day04 = day(4) { input ->
    val lines = input.lines()

    part1(expected = 16) { lines.sumOf { it.minInstructions() } }
    part2(expected = 29) { lines.joinToString("").minInstructions() }
}