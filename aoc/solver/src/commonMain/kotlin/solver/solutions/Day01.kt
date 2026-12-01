package solver.solutions

import solver.day
import util.collection.product

val Day01 = day(1) { input ->
    val ids = input.lines().map { it.toInt() }

    part1 {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .take(3)
            .product()
    }

    part2 {
        ids.distinct().sortedByDescending { id -> ids.count { it == id } }
            .takeLast(3)
            .product()
    }
}