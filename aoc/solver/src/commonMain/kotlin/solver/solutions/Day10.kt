package solver.solutions

import solver.day
import util.collection.getIntsFromLine
import util.collection.product

val Day10 = day(10) { input ->
    val machines = input.lines().map { line ->
        val parts = line.split(' ')

        val lights = parts.first().removeSurrounding("[", "]")
            .foldIndexed(0) { i, acc, c -> if (c == '#') acc or (1 shl i) else acc}
        val joltage = getIntsFromLine(parts.last().removeSurrounding("{", "}"))
        val buttons = parts.drop(1).dropLast(1).map {
            getIntsFromLine(it.removeSurrounding("(", ")")).fold(0) { acc, i -> acc or (1 shl i) }
        }

        Triple(lights, buttons, joltage)
    }

    part1(expected = 7) {
        machines.sumOf { (targetLights, buttons) ->
            generateSequence(1, Int::inc).first { repeat ->
                buttons.product(repeat).any {
                    var current = 0
                    for (button in buttons) {
                        current = current xor button
                    }

                    current == targetLights
                }
            }
        }
    }
}