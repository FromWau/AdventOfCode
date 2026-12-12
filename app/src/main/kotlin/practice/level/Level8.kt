package practice.level

import practice.Point
import practice.Robo

object Level8 {
    const val DEBUG = false

    operator fun invoke() {
        require(work("F3 R F1", 10) == 1L)
        require(work("F3 R F1", 1_000_000_000_000) == 7L)
    }

    fun work(program: String, n: Long): Long {
        println("$program -- $n")
        val tokens = program.trim().split(' ')

        var step: Long = 0
        var pass: Long = 0


        val robo = Robo(pos = START_POS).apply {
            val walked: MutableSet<Pair<Point, Point>> = mutableSetOf(this.pos to this.facing)
            if (DEBUG) println("$pass ${this.pos - START_POS} ${this.facing.facingToString()}")

            while (step < n) {
                val token = tokens[((tokens.size + step) % tokens.size).toInt()]
                this.run(token)
                if (this.pos to this.facing in walked) {
                    println("already there")
                    break
                }
                walked += this.pos to this.facing

                step++

                val passDone = ((tokens.size + step) % tokens.size) == 0L
                if (passDone) {
                    pass++
                    if (DEBUG) println("$pass ${this.pos - START_POS} ${this.facing.facingToString()}")
                }
            }
        }



        println("cycle end: $step")


        return robo.pos.distance(START_POS).also {
            if (DEBUG) println("result $it")
        }
    }

    val MAP: String = """
.......#.
..#......
.........
#....#...
...S.....
........#
..#...... 
    """.trimIndent()

    val WALLS: Set<Point>
        get() {
            return MAP.trim().lines().flatMapIndexed { row, line ->
                line.mapIndexedNotNull { col, ch ->
                    if (ch == '#') Point(row, col) else null
                }
            }.toSet()
        }

    val START_POS: Point
        get() {
            MAP.trim().lines().forEachIndexed { row, line ->
                line.forEachIndexed { col, ch ->
                    if (ch == 'S') return Point(row, col)
                }
            }

            error("not start found")
        }

    fun Point.canWalkThere(): Boolean {
        val inBounds = this.row in (0..MAP.lines().size) && this.col in (0..MAP.lines().size)
        return inBounds && this !in WALLS
    }

    fun Robo.run(token: String) {
        val action = token.take(1)
        val count = token.drop(1).let {
            if (it.isBlank()) 1L else it.toLongOrNull() ?: error("not a number $it")
        }

        when (action) {
            "L" -> this.left(count)
            "R" -> this.right(count)
            "F" -> {
                repeat(count.toInt()) {
                    if (this.lookingAt.canWalkThere()) this.move()
                }
            }
        }
    }
}