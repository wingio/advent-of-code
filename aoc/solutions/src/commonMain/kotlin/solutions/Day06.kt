package solutions

import util.graph.Graph
import util.graph.GraphNode
import util.graph.bfsWithDistance
import util.graph.triangulate
import util.point.Point

class Day06(input: String): Day(input) {

    val instructions = input.lines().map { line ->
        line.split("-").let { (id, lights) ->
            id.toInt() to lights.split(",").map(String::toInt)
        }
    }

    val graph = Graph<Int>().apply {
        val nodes = mutableMapOf<Int, GraphNode<Int>>()
        fun nodeFor(id: Int) = nodes.getOrPut(id) { addNode(id) }

        instructions.forEach { (light, connected) ->
            val from = nodeFor(light)
            connected.forEach { other ->
                val to = nodeFor(other)
                addEdge(from, to)
                addEdge(to, from)
            }
        }
    }

    override val part1Expected = 6
    override fun part1(): Int {
        val depths = HashMap<Int, ArrayList<Int>>()

        graph.filter { it.edges.size == 2 }.forEach { corner ->
            graph.bfsWithDistance(corner).forEach { (node, dist) ->
                depths.getOrPut(node.value, ::ArrayList).add(dist)
            }
        }

        return depths.entries.first { (_, dists) -> dists.size == 4 && dists.distinct().size == 1 }.key
    }

    override val part2Expected = "12,22"
    override fun part2(): String? {
        val nodesById = graph.associateBy { it.value }

        val coordinates = mapOf(
            1 to Point(47, 30),
            2 to Point(29, 59),
            3 to Point(56, 35)
        )

        val knownPoints = coordinates.entries.associateTo(HashMap()) { (id, point) ->
            nodesById.getValue(id) to point
        }

        repeat(4) {
            knownPoints.keys.toList().forEach { node ->
                node.edges.forEach { goal ->
                    if (goal !in knownPoints) {
                        graph.triangulate(knownPoints, goal)?.let { knownPoints[goal] = it }
                    }
                }
            }
        }

        return graph.triangulate(knownPoints, graph.find { it.value == 2026 }!!)?.let { "${it.x},${it.y}" }
    }

}