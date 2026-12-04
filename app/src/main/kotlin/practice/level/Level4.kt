package practice.level

import practice.Point

object Level4 {
    operator fun invoke() {
        val tree = '#'

        fun Point.neighbors(): List<Point> {
            val offset = (-1..1)
            return offset.flatMap { row -> offset.map { col -> Point(row, col) } }
                .filter { it != Point.Zero }
                .map { this + it }
        }

        fun parse(input: String): Set<Point> {
            val data: List<String> = input.lines().flatMap { it.split("/") }
            return data.flatMapIndexed { row, cols ->
                cols.mapIndexedNotNull { col, cell ->
                    if (cell == tree) Point(row, col) else null
                }
            }.toSet()
        }

        fun treeCount(input: String): Int {
            val trees = parse(input)

            return trees
                .map { it.neighbors().count { neighbor -> neighbor in trees } }
                .count { it in 2..3 }
        }

        require(4 == treeCount("##./##./..."))
        require(4 == treeCount(".#./###/.#."))
        require(4 == treeCount("#.#.#/.###./##.##/.###./#.#.#"))
    }
}