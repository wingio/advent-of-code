package solutions

class Day02(input: String): Day(input) {

    private val pattern = "roygbv"
    private val distanceMap = buildMap {
        pattern.forEachIndexed { i, char ->
            repeat(pattern.length) { d ->
                put(char to pattern[(i + d + 1) % pattern.length], d + 1)
            }
        }
    }

    override val part1Expected = 16
    override fun part1(): Int {
        var curr = 'r'
        return input.sumOf { char ->
            distanceMap.getValue(curr to char).also { curr = char }
        }
    }

    override val part2Expected = 32
    override fun part2(): Int {
        val remaining = input.groupingBy { it }.eachCount().toMutableMap()
        var curr = 'r'
        var total = 0

        while (remaining.isNotEmpty()) {
            val next = remaining.keys.maxBy { distanceMap[curr to it]!! }
            total += distanceMap[curr to next]!!.also { curr = next }

            if (remaining[next]!! == 1) remaining.remove(next)
            else remaining[next] = remaining[next]!! - 1
        }
        return total
    }

}