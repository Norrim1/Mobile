package org.example

fun main() {
    val targetNum = (0..10).random()
    println("Угадайте число от 1 до 10")
    var number = readln().toInt()

    while (targetNum != number) {
        if (targetNum > number) {
            println("Мало")
        } else {
            println("Много")
        }
        number = readln().toInt()
    }
    println("Угадал")
}
