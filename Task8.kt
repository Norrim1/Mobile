package org.example

import kotlin.math.sqrt

class Vector(val x: Double, val y: Double, val z: Double) {
    fun length(): Double {
        return sqrt(sqr(x) + sqr(y) + sqr(z))
    }
    infix fun scal(second: Vector): Double {
        return x*second.x + y*second.y + z*second.z
    }

    operator fun times(second: Vector): Double {
        return x*second.x + y*second.y + z*second.z
    }
}

fun scalout(first: Vector, second: Vector): Double {
    return first.x*second.x + first.y*second.y + first.z*second.z
}

fun main() {
    val line1 = Vector(1.0, 2.0, 3.0)
    val line2 = Vector(3.0, 2.0, 1.0)
    println(line1.length())
    println(line1.scal(line2))
    println(line1 * line2)
    println(scalout(line1, line2))
}