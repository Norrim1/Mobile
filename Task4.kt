package org.example

fun main() {
    print("Enter prime numbers amount ")
    val num = readln().toInt()
    var count = 0
    var number = 2
    while (count < num) {
        if (prime(number)) {
            count++
            println("${count}-ое число: $number")
        }
        number++
    }
}

fun prime(num: Int): Boolean {
    if (num < 2) return false
    if (num == 2) return true
    if (num % 2 == 0) return false
    var i = 3
    while (i * i <= num) {
        if (num % i == 0) {
            return false
        }
        i += 2
    }
    return true
}