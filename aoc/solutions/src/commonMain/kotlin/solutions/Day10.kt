package solutions

import util.algo.dijkstra
import util.collection.productOf
import util.grid.Grid
import util.grid.filterPoints

class Day10(input: String): Day(input) {

    val regions = input.split("\n\n").map { Grid.charGrid(it) }

    override val part1Expected = 48384L
    override fun part1() = regions.productOf { region ->
        region.filterPoints { it == '@' }.sumOf { robot ->
            val goal = region.points.first { region[it] == 'S' && it.x >= robot.x }
            region.dijkstra(robot, goal).first
        }
    }

    override val part2Expected = 11424L
    override fun part2() = null // TODO: Write a multi-dijkstra or something

}