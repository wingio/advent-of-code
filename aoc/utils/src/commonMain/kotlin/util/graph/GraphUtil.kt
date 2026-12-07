package util.graph

import util.point.Point
import util.point.manhattanRadius

fun <T> Graph<T>.bfs(start: GraphNode<T>): Sequence<GraphNode<T>> {
    require(start in nodes) { "Start missing from graph" }
    return sequence {
        val visited = mutableSetOf(start)
        val queue = ArrayDeque<GraphNode<T>>()
        queue.addLast(start)

        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            yield(node)
            for (neighbor in node.edges) {
                if (visited.add(neighbor)) queue.addLast(neighbor)
            }
        }
    }
}

fun <T> Graph<T>.bfsWithDistance(start: GraphNode<T>): Sequence<Pair<GraphNode<T>, Int>> {
    require(start in nodes) { "Start missing from graph" }
    return sequence {
        val visited = mutableSetOf(start)
        val queue = ArrayDeque<Pair<GraphNode<T>, Int>>()
        queue.addLast(start to 0)

        while (queue.isNotEmpty()) {
            val (node, distance) = queue.removeFirst()
            yield(node to distance)
            for (neighbor in node.edges) {
                if (visited.add(neighbor)) queue.addLast(neighbor to distance + 1)
            }
        }
    }
}

private data class DistanceFromPoint(val coordinate: Point, val distance: Int)

fun <T> Graph<T>.triangulate(
    points: Map<GraphNode<T>, Point>,
    goal: GraphNode<T>,
): Point? {
    val sets = Array(points.size) { HashSet<Point>() }

    val distances = points.map { (start, coordinate) ->
        val (_, distance) = bfsWithDistance(start).first { (node) -> node === goal }
        DistanceFromPoint(coordinate, distance)
    }

    distances.zip(sets).forEach { (point, candidates) ->
        for (candidate in point.coordinate.manhattanRadius(point.distance)) {
            candidates += candidate
        }
    }

    return sets.reduceOrNull(Set<Point>::intersect)?.singleOrNull()
}