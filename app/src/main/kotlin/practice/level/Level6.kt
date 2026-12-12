package practice.level

import practice.Point

object Level6 {
    operator fun invoke() {
        require(squareCount("##/##") == 1)
        require(squareCount(".#./#.#/.#.") == 1)
        require(squareCount(".#../...#/#.../..#.") == 1)
        require(squareCount("###/###/###") == 6)
        require(squareCount("####/####/####/####") == 20)
        require(squareCount("#####/#####/#####/#####/#####") == 50)
    }


    private fun squareCount(input: String): Int {
        val trees = trees(input)

        return trees.sumOf { a ->
            trees.count { b ->
                val side = b - a
                val isCountingSide = side.row > 0 && side.col >= 0
                if (!isCountingSide) return@count false

                val c = b + side.left()
                if (c !in trees) return@count false

                val d = a + side.left()
                if (d !in trees) return@count false

                true
            }
        }
    }

    private fun trees(input: String): Set<Point> {
        return input.trim().split('/').flatMapIndexed { row, line ->
            line.mapIndexedNotNull { col, ch -> if (ch == '#') Point(row, col) else null }
        }.toSet()
    }
}