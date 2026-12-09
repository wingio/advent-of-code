package solutions

import util.point.Point

class Day07(input: String): Day(input) {

    val locations = input.lines().associate { it.split(" ").first() to it.substringAfter(' ') }

    override val part1Expected = "10185,13797"
    override fun part1() = locations.find("SHOVEL").let { (x, y) -> "$x,$y" }

    override fun part2() = "TODO: Solve"

}

private fun Map<String, String>.find(name: String): Point {
    val instruction = get(name)?.split(' ') ?: error("Location $name does not exist")
    return when(instruction[1]) {
        "between" -> (find(instruction[2]) + find(instruction[4])) / 2
        "at" -> Point.fromLine(instruction.last())
        else -> find(instruction.last()) + Point.fromLine(instruction[1])
    }
}