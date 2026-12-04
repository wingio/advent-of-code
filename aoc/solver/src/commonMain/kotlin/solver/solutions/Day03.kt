package solver.solutions

import solver.day
import util.grid.Grid
import util.point.Point
import util.point.manhattanDistance
import kotlin.math.abs

val Day03 = day(3) { input ->
    val grid = Grid.charGrid(input)
    val trees = grid.entries.filter { it.value == '#' }.map { it.key }

    part1(expected = 2) {
        trees.sumOf { top ->
            trees.filter { it.x == top.x && it.y > top.y }.count { bottom ->
                val adjacent = Point(bottom.y - top.y, 0)
                grid[bottom + adjacent] == '#' && grid[top + adjacent] == '#'
            }
        }
    }

    part2(expected = 3) {
        trees.sumOf { tLeft ->
            trees.filter { it != tLeft && it.x > tLeft.x }
                .count { tRight ->
                    val distX = abs(tLeft.x - tRight.x)
                    val distY = abs(tLeft.y - tRight.y)

                    val bLeft = Point(tLeft.x - distY, tLeft.y - distX)
                    val bRight = Point(tRight.x - distY, tRight.y - distX)
                    tLeft.manhattanDistance(bRight) == tRight.manhattanDistance(bLeft)
                            && grid[bLeft] == '#' && grid[bRight] == '#'
                }
        }
    }
}