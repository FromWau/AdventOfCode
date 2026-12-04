package practice.level

import practice.Point

object Level5 {
    operator fun invoke() {
        require(triangle(parse("##/#.")) == 1)
        require(triangle(parse("#.#/.../#.#")) == 4)
        require(triangle(parse("###/#.#/###")) == 12)
        require(triangle(parse("..#../...../#.#.#/...../..#..")) == 8)
        require(triangle(parse(".#../...#/#.../..#.")) == 4)
    }
}

fun triangle(trees: Set<Point>): Int {
    return trees.sumOf { a ->
        val bPoints = trees.filter { it != a }
        bPoints
            .map { b -> a + (b - a).left() }
            .count { it in trees }
    }
}

fun parse(input: String): Set<Point> {
    val data: List<String> = input.lines().flatMap { it.split("/") }
    return data.flatMapIndexed { row, cols ->
        cols.mapIndexedNotNull { col, cell ->
            if (cell == '#') Point(row, col) else null
        }
    }.toSet()
}