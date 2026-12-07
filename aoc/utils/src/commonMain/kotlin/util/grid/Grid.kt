package util.grid

import util.point.Point
import kotlin.experimental.ExperimentalNativeApi

/**
 * Represents a 2D coordinate plane.
 *
 * Each row must be the same length and there must be at least one row
 */
@OptIn(ExperimentalNativeApi::class)
class Grid<T>(
    private val matrix: Array<Array<T>>
) {

    init {
        assert(matrix.distinctBy { it.size }.size == 1) { "All rows must be the same length" }
        assert(matrix.isNotEmpty()) { "Grid must have at least one row" }
    }

    /**
     * A map containing every point in this grid and its
     * corresponding item
     */
    val entries: Map<Point, T>
        field = buildMap {
            matrix.forEachIndexed { y: Int, row -> row.forEachIndexed { x: Int, item -> set(Point(x, y), item) } }
        }.toMutableMap()

    val rows = matrix.indices
    val cols = matrix.first().indices

    val height = matrix.size
    val width = matrix.first().size
    val size = height * width

    val points: Set<Point> get() = entries.keys
    val items: List<T> get() = entries.values.toList()

    /**
     * Retrieves an entity at the specified [point] or null if it is out of bounds
     */
    operator fun get(point: Point): T? {
        return entries[point]
    }

    /**
     * Retrieves an entity at the specified [point]
     *
     * @throws IndexOutOfBoundsException If the specified [point] is out
     * of the bounds of this grid
     */
    fun getValue(point: Point): T {
        if (point !in this) throw IndexOutOfBoundsException("Point $point not within bounds of grid: ($height, $width)")
        return entries[point]!!
    }

    /**
     * Retrieves an entity at the specified [point]
     * or defaults to [default] if it is out of bounds
     */
    fun getOrDefault(point: Point, default: T): T {
        return entries[point] ?: default
    }

    /**
     * Sets the item at a given [point]
     *
     * @throws IndexOutOfBoundsException If the specified [point] is out
     * of the bounds of this grid
     */
    operator fun set(point: Point, item: T) {
        if (point !in this) throw IndexOutOfBoundsException("Point $point not within bounds of grid: ($height, $width)")
        entries[point] = item
    }

    /**
     * Removes an item at the specified [point]
     */
    fun remove(point: Point): T? {
        return entries.remove(point)
    }

    /**
     * Removes all items at each of the specified [points]
     */
    fun removeAll(points: Collection<Point>) {
        if (points.isEmpty()) return
        for (point in points) {
            if (getValue(point) == null) continue
            remove(point)
        }
    }

    /**
     * Checks whether the specified [point]
     * is within the bounds of this grid
     */
    operator fun contains(point: Point): Boolean {
        return point.y in rows && point.x in cols
    }

    override fun toString(): String {
        return entries.keys.chunked(width).joinToString("\n") {
            it.map(::get).joinToString("")
        }
    }

    companion object {

        fun charGrid(str: String): Grid<Char> {
            return Grid(str.lines().map { it.toList().toTypedArray() }.toTypedArray())
        }

        fun intGrid(str: String): Grid<Int> {
            return Grid(str.lines().map { it.toList().map { c -> c.toString().toInt() }.toTypedArray() }.toTypedArray())
        }

    }

}

fun Grid(width: Int, height: Int) = Grid(width, height) { '.' }
inline fun <reified T> Grid(width: Int, height: Int, initializer: (Point) -> T) = Grid(
    Array(height) { y ->
        Array(width) { x ->
            initializer(Point(x, y))
        }
    }
)