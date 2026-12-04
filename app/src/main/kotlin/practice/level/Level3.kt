package practice.level

import practice.Point
import practice.Robo

object Level3 {
    operator fun invoke() {
        Robo(facing = Point.Right).apply {
            var steps = 0
            var length = 1
            loop@ while (true) {
                repeat(2) {
                    repeat(length) {
                        move(1)
                        steps++
                        if (steps == 2026) break@loop
                    }
                    right()
                }
                length++
            }

            println(steps)
            println(pos)
            println(pos.distance0())
        }
    }
}