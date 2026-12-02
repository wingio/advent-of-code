package solver.solutions

import solver.day

val Day02 = day(2) { input ->
    val pattern = "roygbv"
    val distanceMap = buildMap {
        pattern.forEachIndexed { i, char ->
            repeat(pattern.length) { d ->
                put(char to pattern[(i + d + 1) % pattern.length], d + 1)
            }
        }
    }

    part1(expected = 16) {
        var curr = 'r'
        input.sumOf { char ->
            distanceMap.getValue(curr to char).also { curr = char }
        }
    }

    part2(expected = 32) {
        val remaining = input.groupingBy { it }.eachCount().toMutableMap()
        var curr = 'r'
        var total = 0

        while (remaining.isNotEmpty()) {
            val next = remaining.keys.maxBy { distanceMap[curr to it]!! }
            total += distanceMap[curr to next]!!.also { curr = next }

            if (remaining[next]!! == 1) remaining.remove(next)
            else remaining[next] = remaining[next]!! - 1
        }; total
    }
}