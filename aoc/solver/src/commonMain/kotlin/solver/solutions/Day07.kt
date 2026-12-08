package solver.solutions

import solver.day
import util.point.Point

val Day07 = day(7) { input ->
    val locations = input.lines().associate { it.split(" ").first() to it.substringAfter(' ') }

    part1(expected = "10185,13797") { locations.find("SHOVEL").let { (x, y) -> "$x,$y" } }
    part2 { /* TODO: Solve */ }
}

private fun Map<String, String>.find(name: String): Point {
    val instruction = get(name)?.split(' ') ?: error("Location $name does not exist")
    return when(instruction[1]) {
        "between" -> (find(instruction[2]) + find(instruction[4])) / 2
        "at" -> Point.fromLine(instruction.last())
        else -> find(instruction.last()) + Point.fromLine(instruction[1])
    }
}