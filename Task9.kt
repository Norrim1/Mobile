package org.example

open class Vehicle() {
    open val speed: Int = 50
    open val name: String = "Транспортное средство"
    open fun start() {
        println("$name начало движение со скоростью $speed км/ч")
    }
    open fun stop() {
        println("$name остановилось")
    }
}

class Boat : Vehicle() {
    override val speed: Int = 70
    override val name: String = "Лодка"
    override fun start() {
        println("$name поплыла со скоростью $speed км/ч")
    }
    override fun stop() {
        println("$name причалила")
    }
}

class Tank : Vehicle() {
    override val speed: Int = 30
    override val name: String = "Танк"
    override fun start() {
        println("$name поехал со скоростью $speed км/ч")
    }
    override fun stop() {
        println("$name остановился")
    }
}

class Plane : Vehicle() {
    override val speed: Int = 1200
    override val name: String = "Самолет"
    override fun start() {
        println("$name полетел со скоростью $speed км/ч")
    }
    override fun stop() {
        println("$name приземлился")
    }
}

fun main() {
    val auto = Vehicle()
    val tank = Tank()
    val plane = Plane()
    val boat = Boat()
    auto.start()
    auto.stop()
    tank.start()
    tank.stop()
    plane.start()
    plane.stop()
    boat.start()
    boat.stop()
}