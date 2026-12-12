package practice.level

import practice.Point
import practice.Robo


object Level7 {
    const val DEBUG = false

    operator fun invoke() {
        require(work(program = "F2 R F1 L F3", 5) == 6L)
        require(work(program = "F2 R F1 L F3", 7) == 8L)
        require(work(program = "F2 R F1 L F3", 12) == 14L)

        println(work(program = "F2 R F1 L F3", 1_000_000_007))
        println(work(program = "F2 R F1 L F3", 1_000_000_003))
        println(work(program = "F2 R F1 L F3", 5_000_000_003))

        require(work(program = "F1 R F2", 6) == 4L)
        require(work(program = "F1 R F2", 7) == 5L)
        require(work(program = "F1 R F2", 10) == 2L)
        println(work(program = "F1 R F2", 12))
        println(work(program = "F1 R F2", 1_000_000_001))
    }

    fun work(program: String, n: Long): Long {
        val tokens = program.trim().split(' ')

        val robo = Robo().apply {
            // apply full program cycle
            val howManyFullCycles = n / tokens.size
            val (offset, leftRotations) = calcFullCycle(tokens)
            require(leftRotations in 0..3)
            val walksInSquare = leftRotations == 1L || leftRotations == 3L
            val walksInUTurn = leftRotations == 2L
            val walksStraight = leftRotations == 0L

            // Facing / Offset
            val offsetMap: Map<Point, Point> = listOf(Point.Up, Point.Left, Point.Down, Point.Right)
                .associateWith { facing ->
                    // offset is measured from Up dir
                    // so we need to rotate offset this times left
                    val offsetRotatedLeftCount = Point.Up.leftTurnsUntil(facing)
                    var alignedOffset: Point = offset
                    repeat((offsetRotatedLeftCount % 4).toInt()) {
                        alignedOffset = alignedOffset.left()
                    }

                    alignedOffset
                }

            if (walksStraight) {
                val alignedOffset = offsetMap[this.facing]!!
                this.pos += alignedOffset * howManyFullCycles

                if (DEBUG) println("jumping by $alignedOffset")
            }

            if (walksInSquare || walksInUTurn) {
                repeat((howManyFullCycles % 4).toInt()) {
                    val alignedOffset = offsetMap[this.facing]!!
                    this.pos += alignedOffset
                    this.left(leftRotations)

                    if (DEBUG) println("jumping by $alignedOffset")
                }
            }


            // do reminder steps
            var step: Long = howManyFullCycles * tokens.size
            while (step < n) {
                if (DEBUG) print("#${step + 1} ")
                val token = tokens[(((tokens.size + step) % tokens.size).toInt())]
                this.run(token)
                step++
            }
        }

        return robo.pos.distance0().also {
            if (DEBUG) {
                println("result: $it")
                println()
                println()
            }
        }
    }

    fun Point.leftTurnsUntil(targetFacing: Point): Long {
        var i = this
        var leftRotationCount: Long = 0

        while (true) {
            if (leftRotationCount > 4) error("not found")

            if (i == targetFacing) break

            i = when (i) {
                Point.Up -> Point.Left
                Point.Left -> Point.Down
                Point.Down -> Point.Right
                Point.Right -> Point.Up
                else -> error("not a direction")
            }
            leftRotationCount++
        }

        return leftRotationCount
    }

    fun calcFullCycle(tokens: List<String>): Pair<Point, Long> {
        val robo = Robo().apply {
            for (token in tokens) this.run(token)
        }

        return robo.pos to Point.Up.leftTurnsUntil(robo.facing)
    }

    fun Robo.run(token: String) {
        val action = token.take(1)
        val count = token.drop(1).let {
            if (it.isBlank()) 1L else it.toLongOrNull() ?: error("not a number $it")
        }

        when (action) {
            "L" -> this.left(count)
            "R" -> this.right(count)
            "F" -> this.move(count)
        }

        if (DEBUG) println("$token ${this.pos} ${this.facing}")
    }
}
