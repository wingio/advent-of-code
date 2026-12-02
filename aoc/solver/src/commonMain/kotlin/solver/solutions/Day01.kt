package solver.solutions

import solver.day
import util.collection.product

val Day01 = day(1) { input ->
    val ids = input.lines().map { it.toInt() }

    part1(expected = 186276) {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .take(3)
            .product()
    }

    part2(expected = 193050) {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .takeLast(3)
            .product()
    }
}