package solutions

import kotlin.math.absoluteValue
import kotlin.math.roundToInt

typealias Point = Pair<Double, Double>

class Day07(input: String): Day(input) {

    private val equations = input.parse().values.flatten()

    override val part1Expected = "10185,13797"
    override fun part1() = solve("SHOVEL")
    override fun part2() = solve("X")

    private fun solve(name: String): String = solved[name]?.takeIf { it.terms.size == 1 }?.let { (terms, rhs) ->
        "${(rhs.first / terms[name]!!).roundToInt()},${(rhs.second / terms[name]!!).roundToInt()}"
    } ?: return "No solution"

    private val solved by lazy {
        val solved = HashMap<String, Equation>()

        // https://en.wikipedia.org/wiki/Gaussian_elimination
        for (eq in equations) {
            solved.forEach { (pivot, known) -> eq.elim(pivot, known) }

            val pivot = eq.terms.keys.firstOrNull() ?: break
            solved.values.forEach { known -> known.elim(pivot, eq) }

            solved[pivot] = eq
        }
        solved
    }

}

private data class Equation(val terms: HashMap<String, Double>, var rhs: Point) {

    fun elim(variable: String, other: Equation) {
        val mine = terms[variable] ?: return
        val factor = mine / other.terms[variable]!!

        rhs = (rhs.first - other.rhs.first * factor) to (rhs.second - other.rhs.second * factor)
        other.terms.forEach { (name, coeff) -> terms[name] = (terms[name] ?: 0.0) - factor * coeff }

        terms.remove(variable)
        terms.values.removeAll { it.absoluteValue <= 1e-9 }
    }

}

private fun parsePoint(string: String): Point = string.split(',').map { it.toDouble() }.let { (x, y) -> Point(x, y) }
private fun String.parse(): Map<String, HashSet<Equation>> = buildMap {
    lines().forEach { line ->
        val parts = line.split(' ')
        val target = parts.first()
        getOrPut(target, ::HashSet).add(when (parts[2]) {
            "between" -> Equation(terms = hashMapOf(target to 2.0, parts[3] to -1.0, parts.last() to -1.0), rhs = Point(0.0, 0.0)) // 2t - a - b = (0,0)
            "at" -> Equation(terms = hashMapOf(target to 1.0), rhs = parsePoint(parts.last())) // t = (6,7)
            else -> Equation(terms = hashMapOf(target to 1.0, parts.last() to -1.0), rhs = parsePoint(parts[2])) // t - a = (6,7)
        })
    }
}