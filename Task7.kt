package org.example

class CalcList(val arr: IntArray) {
    fun sum(): Int {
        var total = 0
        for (i in arr.indices) {
            if(arr[i] > 0) {
                total += arr[i]
            }
        }
        return total
    }
    fun multiply(): Int {
        var total = 1
        for (element in arr) {
            total *= element
        }
        return total
    }
    fun avg(): Int {
        var totalAvg = 0
        var count = 0
        for (element in arr) {
            totalAvg += element
            count++
        }
        totalAvg /= count
        return totalAvg
    }
}

fun main() {
    val numbers = intArrayOf(1, 3, 2, 5, 4, 6, 7, 99, 9, 10)
    val list = CalcList(numbers)
    println(list.sum())
    println(list.multiply())
    println(list.avg())
}