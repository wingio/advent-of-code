package util.point

import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

/**
 * Gets all points in a particular [direction]
 * with a distance of [count].
 *
 * Note that any of these points may be out of bounds.
 */
fun Point.extend(direction: Direction, count: Int) = List(count) { this + direction * it }

/**
 * Gets the distance between this and another [Point] along axes at right angles.
 */
fun Point.manhattanDistance(other: Point) = abs(x - other.x) + abs(y - other.y)

/**
 * Gets the straight line distance between this and another [Point].
 */
fun Point.euclideanDistance(other: Point) = sqrt((x.toFloat() - other.x).pow(2) + (y.toFloat() - other.y).pow(2))

/**
 * Get all points on a radius around [Point] at [radius]
 *
 * @param radius
 */
fun Point.manhattanRadius(radius: Int): List<Point> {
    if (radius < 0) return emptyList()
    if (radius == 0) return listOf(this)

    return buildList(4 * radius) {
        for (i in 0 until radius) {
            val inv = radius - i // Inverted position
            add(Point(x + i, y + inv))
            add(Point(x + inv, y - i))
            add(Point(x - i, y - inv))
            add(Point(x - inv, y + i))
        }
    }
}

/**
 * Gets all the neighboring points in the [cardinal directions][Direction.CARDINALS].
 *
 * Note that any of these points may be out of bounds.
 */
fun Point.cardinalNeighbors() = Direction.CARDINALS.map { this + it }

/**
 * Gets all the neighboring points in all directions.
 *
 * Note that any of these points may be out of bounds.
 */
fun Point.allNeighbors() = Direction.ALL.map { this + it }

val Point.up get() = plus(Direction.North)
val Point.down get() = plus(Direction.South)
val Point.left get() = plus(Direction.West)
val Point.right get() = plus(Direction.East)