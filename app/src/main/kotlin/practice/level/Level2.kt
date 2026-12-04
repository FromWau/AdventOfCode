package practice.level

import practice.Point
import practice.Robo

object Level2 {
    operator fun invoke() {
        val rawMap = """
            .........
            ...#.....
            .........
            .#....#..
            .........
            ....S....
            .........
        """.trimIndent()

        val map = rawMap.lines().map { it.toCharArray() }
        val walls = map.flatMapIndexed { row, cols ->
            cols.mapIndexed { col, cell: Char -> if (cell == '#') Point(row, col) else null }
                .filterNotNull()
        }.toSet()

        val startPos = map.flatMapIndexed { row, cols ->
            cols.mapIndexed { col, cell: Char -> if (cell == 'S') Point(row, col) else null }
                .filterNotNull()
        }.first()

        fun Point.inBounds(): Boolean =
            this.row >= 0 && this.col >= 0 && this.row < map.size && this.col < map[0].size

        fun Robo.safeWalk(): Robo = this.apply {
            if (lookingAt.inBounds() && lookingAt !in walls) {
                this.move(1)
            }
        }

        fun Robo.exec(instructions: String) = this.apply {
            instructions.trim().split(" ").forEach { instruction ->
                val action = instruction.take(1)
                val count: Int = instruction.drop(1).takeIf { it.isNotBlank() }
                    ?.let { it.toIntOrNull() ?: error("not a number") }
                    ?: 1

                when (action) {
                    "L" -> repeat(count) { left() }
                    "R" -> repeat(count) { right() }
                    "F" -> repeat(count) { safeWalk() }
                    else -> error("unknown instruction $instruction")
                }
            }
        }

        fun robo(block: Robo.() -> Unit): Robo = Robo(pos = startPos).apply { block() }

        robo {
            exec("F2")
            require(uniqueVisits == 3)
        }

        robo {
            exec("F9")
            require(uniqueVisits == 6)
        }

        robo {
            exec("F2 R F9 R F9 R F9 R F9")
            require(uniqueVisits == 18)
        }

        robo {
            exec("L F3 R F9 R F2 R F9")
            require(uniqueVisits == 8)
        }
    }
}