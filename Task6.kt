package org.example

import kotlin.math.sqrt

fun main() {
    println("A ")
    val a = readln().toDouble()
    println("B ")
    val b = readln().toDouble()
    println("C ")
    val c = readln().toDouble()
    println(sqr(b))
    println(discriminant(a, b, c))
    println(rootsNumber(a, b, c))
    quadraticRoot(a, b, c)
}

fun sqr(n: Double): Double {
    return n * n
}

fun discriminant(a: Double, b: Double, c: Double): Double {
    return sqr(b) - 4 * a * c
}

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    val dis = discriminant(a, b, c)
    return when {
        dis > 0 -> 2
        dis == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    val dis = discriminant(a, b, c)
    val rootCount = rootsNumber(a, b, c)
    when (rootCount) {
        2 -> {
            val x1 = (-b + sqrt(dis)) / (2 * a)
            val x2 = (-b - sqrt(dis)) / (2 * a)
            println("X1 = $x1")
            println("X2 = $x2")
        }
        1 -> {
            val x = -b / (2 * a)
            println("X = $x")
        }
        0 -> {
            println("Нет действительных корней")
        }
    }
}