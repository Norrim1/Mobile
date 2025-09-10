package org.example

/* Функции работали до какого-то момента, но IDE начал выдавать ошибку Kotlin Daemon, поэтому всё в комменте

val numbers = intArrayOf(1, 3, 2, 5, 4, 6, 7, 99, 9, 10)

fun main() {}
    funFor(numbers)
    funWhile(numbers)
    funForEach(numbers)
    multiplyFor(numbers)
    multiplyWhile(numbers)
    multiplyForEach(numbers)
    multiplyReduce(numbers)
    multiplyMinMax(numbers)
}

fun funFor(arr: IntArray) {
    for (i in 1 until arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
    }
}

fun funWhile(arr: IntArray) {
    var i = 1
    while (i < arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
        i++
    }
}

fun funForEach(arr: IntArray) {
    arr.forEachIndexed { i, num -> /* Иначе не удастся проводить сравнение с соседними элементами */
        if (i > 0 && i < arr.size - 1) {
            if (num > arr[i - 1] && num > arr[i + 1]) {
                println(arr[i])
            }
        }
    }
}

fun multiplyFor(arr: IntArray) {
    var total = 1
    var max = arr[0]
    var min = arr[0]
    for (i in arr.indices) {
        total *= arr[i]
        if(arr[i] > max) max = arr[i]
        if(arr[i] < min) min = arr[i]
    }
    println("Total: $total, max: $max, min: $min")
}

fun multiplyWhile(arr: IntArray) {
    var total = 1
    var max = arr[0]
    var min = arr[0]
    var i = 0
    while (i < arr.size) {
        total *= arr[i]
        if(arr[i] > max) max = arr[i]
        if(arr[i] < min) min = arr[i]
        i++
    }
    println("Total: $total, max: $max, min: $min")
}

private fun multiplyForEach(arr: IntArray) {
    var total = 1
    var max = arr[0]
    var min = arr[0]
    arr.forEach { num ->
        total *= num
        if(num > max) max = num
        if(num < min) min = num
    }
    println("Total: $total, max: $max, min: $min")
}

private fun multiplyReduce(arr: IntArray) {
    val total = arr.reduce { i, num -> num * i}
    val max = arr.reduce{ i, num -> if(num > i) num else i }
    val min = arr.reduce{ i, num -> if(num < i) num else i }
    println("Total: $total, max: $max, min: $min")
}

fun multiplyMinMax(arr: IntArray) {
    val total = arr.fold(1) { acc, number -> acc * number }
    val max = arr.max()
    val min = arr.min()
    println("Total: $total, max: $max, min: $min")
} */