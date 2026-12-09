package solver.util

import kotlin.time.Duration
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.TimedValue
import kotlin.time.measureTimedValue

fun <R> measureWithWarmup(
    block: () -> R,
    warmups: Int = 0,
    samples: Int = 1
): TimedValue<R> {
    require(warmups >= 0)
    require(samples > 0)

    repeat(warmups) { measureTimedValue(block) }

    val measurements = List(samples) { measureTimedValue(block) }
    return TimedValue(measurements.first().value, measurements.map { it.duration }.average())
}

fun List<Duration>.average(): Duration {
    require(isNotEmpty())
    return (sumOf { it.inWholeNanoseconds } / size).nanoseconds
}