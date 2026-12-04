object Day3 {
    const val TREE = '#'

    val input: String
        get() {
            val file = Day3::class.java.getResource("day3.txt") ?: error("Not found day3")
            return file.readText().trim()
        }

    operator fun invoke() {
        println("Day3")
        println("Task1")
        for ((trees, input) in examplesT1) {
            require(trees == task(input, simple = true))
        }

        val t1 = task(input, simple = true)
        println(t1)
        require(355 == t1)

        println("Task2")
        for ((trees, input) in examplesT2) {
            require(trees == task(input, simple = false))
        }

        val t2 = task(input, simple = false)
        println(t2)
        require(1573 == t2)
    }


    fun task(input: String, simple: Boolean): Int {
        val map = parseMap(input)
        val treePoints =
            map.indices.flatMap { x ->
                map.indices.map { y ->
                    val p = Point(x, y)
                    if (p.hasTree(map)) p else null
                }
            }
                .filterNotNull()
                .toSet()

        return treePoints.fold(0) { found, point ->
            // check all sizes
            val squaresFoundForPoint = (1..map.size)
                .sumOf { size -> point.countTreeSquares(map, size, simple) }

            found + squaresFoundForPoint
        }
    }


    infix fun parseMap(raw: String): List<CharArray> = raw.lines().map { it.toCharArray() }

    infix fun Point.hasTree(map: List<CharArray>): Boolean =
        map.getOrNull(this.row)?.getOrNull(this.col) == TREE

    fun Point.countTreeSquares(map: List<CharArray>, size: Int, simple: Boolean): Int =
        this.squares(size, simple)
            .count { square -> square.all { it.hasTree(map) } }

    fun Point.squares(size: Int, simple: Boolean): List<List<Point>> {
        if (simple) {
            return listOf(
                listOf(
                    this,
                    this + Point(0, size),
                    this + Point(size, size),
                    this + Point(size, 0),
                )
            )

        } else {
            // add rotated ones :(
            val all = (0..<size).map {
                listOf(
                    this,
                    this + Point(it, size - it),
                    this + Point(size, size - 2 * it),
                    this + Point(size - it, -it),
                )
            }

            return all
        }
    }
}

data class Point(val row: Int, val col: Int) {
    operator fun plus(other: Point) = Point(row = this.row + other.row, col = this.col + other.col)
    operator fun minus(other: Point) = Point(row = this.row - other.row, col = this.col - other.col)
}

val examplesT1: List<Pair<Int, String>> = listOf(
    Pair(
        1,
        """
#...#
.....
.....
.....
#...#
            """.trimIndent()
    ),
    Pair(
        1,
        """
.#..#
.....
.....
.#..#
.....
            """.trimIndent()
    ),

    Pair(
        1,
        """
.....
.....
.##..
.##..
.....
            """.trimIndent()
    ),

    Pair(
        1,
        """
#.###
.##.#
##.##
.#.#.
.##.#
            """.trimIndent()
    ),

    Pair(
        2,
        """
#..#
.##.
.##.
#..#
                """.trimIndent()
    ),

    Pair(
        2,
        """
#...#
.....
..#.#
.....
#.#.#
             """.trimIndent()
    ),

    Pair(
        2,
        """
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
                """.trimIndent()
    ),

    Pair(
        2,
        """
.##..
.##.#
.....
#.##.
..##.
                """.trimIndent()
    ),

    Pair(
        5,
        """
#.#.#
.....
#.#.#
.....
#.#.#
                """.trimIndent()
    ),

    Pair(
        30,
        """
#####
#####
#####
#####
#####
                """.trimIndent()
    ),
)

val examplesT2: List<Pair<Int, String>> = listOf(
    Pair(
        1,
        """
#...#
.....
.....
.....
#...#
                """.trimIndent()
    ),

    Pair(
        1,
        """
.#...
....#
.....
#....
...#.
                """.trimIndent()
    ),

    Pair(
        1,
        """
..#..
.....
#...#
.....
..#..
                """.trimIndent()
    ),

    Pair(
        1,
        """
....#..
.......
#......
.......
......#
.......
..#....
                """.trimIndent()
    ),

    Pair(
        6,
        """
#..#..#
.......
.......
#..#..#
.......
.......
#..#..#
                """.trimIndent()
    ),

    Pair(
        6,
        """
..#....
....#..
.#....#
...#...
#....#.
..#....
....#..
                """.trimIndent()
    ),

    Pair(
        5,
        """
#.###
.##.#
##.##
.#.#.
.##.#
                """.trimIndent()
    ),

    Pair(
        196,
        """
#######
#######
#######
#######
#######
#######
#######
                """.trimIndent()
    ),
)