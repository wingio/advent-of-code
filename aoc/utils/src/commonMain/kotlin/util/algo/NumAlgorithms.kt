package util.algo

import util.collection.product

/**
 * Gets the greatest common divisor for a pair of numbers
 */
tailrec fun gcd(a: Long, b: Long): Long {
    if (b == 0L) return a
    return gcd(b, a.rem(b))
}

/**
 * Calculates the greatest common divisor and ax + by = gcd(a, b)
 *
 * @return Triple containing (in order): GCD, x coefficient, y coefficient
 */
fun extendedEuclidean(a: Long, b: Long): Triple<Long, Long, Long> {
    if (b == 0L) return Triple(a, 1L, 0L)
    val res = extendedEuclidean(b, a.rem(b))
    return Triple(res.first, res.third, res.second - (a / b) * res.third)
}

/**
 * Performs an approximate square root on an integer
 */
fun isqrt(n: Long): Long {
    var x = n
    var y = (x + n / x) / 2

    while (y < x) {
        x = y
        y = (x + n / x) / 2
    }

    return x
}

/**
 * Performs an approximate square root on an integer
 */
fun isqrt(n: Int): Int = isqrt(n.toLong()).toInt()

/**
 * Chinese remainder theorem
 *
 * Finds minimum positive number such that:
 * ```
 * x % nums[i] = rems[i]
 * ```
 *
 * @param nums List of coprime numbers
 * @param rems List of remainders
 */
fun cRem(
    nums: List<Long>,
    rems: List<Long>
): Long {
    val product = nums.product()
    var result = 0L

    for (i in rems.indices) {
        val (_, _, yCoef) = extendedEuclidean(nums[i], product / nums[i])
        val a = rems[i]
        val b = yCoef
        val c = (product / nums[i])
        val rem = product

        result += (a * b * c).rem(rem)
        result = (result.rem(product) + product).rem(product)
    }

    return result
}

fun <T> Collection<Collection<T>>.cartesianProductSeq(): Sequence<List<T>> = sequence {
    if (isEmpty()) {
        yield(emptyList())
        return@sequence
    }

    val lists = this@cartesianProductSeq.toList()
    val indices = IntArray(lists.size)

    while (true) {
        yield(lists.mapIndexed { i, list -> list.elementAt(indices[i]) })

        var carry = lists.lastIndex
        while (carry >= 0 && ++indices[carry] == lists[carry].size) {
            indices[carry] = 0
            carry--
        }

        if (carry < 0) break
    }
}