package org.example

fun main() {
    var count = 0
    var sum = 0.0
    println("Enter num ")
    var number = readln().toDouble()

    while(number != 0.0) {
        count++
        sum += number
        println("Enter num ")
        number = readln().toDouble()
    }

    if (count > 0) {
        val average = sum / count
        println("Num count $count")
        println("Sum: $sum")
        println("Average: $average")
    } else {
        println("Only 0")
    }
}