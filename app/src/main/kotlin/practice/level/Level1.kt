package practice.level

import practice.Point
import practice.Robo

object Level1 {
    operator fun invoke() {
        level1p1()
        level1p2()
        level1p3()
    }

    fun level1p1() {
        var pos = Point.Zero
        var dir = Point.Up

        pos += (dir * 2)
        dir = dir.right()
        pos += (dir * 3)

        println(pos.distance0())
    }

    fun level1p2() {
        var pos = Point.Zero
        var dir = Point.Up

        pos += dir * 3
        dir = dir.right()
        pos += dir * 2
        dir = dir.right()
        pos += dir * 5
        dir = dir.left()
        pos += dir * 1
        dir = dir.left().left()
        pos += dir * 4

        println(pos.distance0())
    }

    fun level1p3() {
        val d = Robo().apply {
            right()
            move(4)
            left()
            move(1)
            left()
            move(6)
            left()
            move(2)
            right()
            right()
            move(3)
            left()
            move(5)
        }.pos.distance0()

        println(d)
    }
}