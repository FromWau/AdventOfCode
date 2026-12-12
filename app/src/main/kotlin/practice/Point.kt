package practice

import kotlin.math.abs

data class Point(val row: Long, val col: Long) {
    constructor(row: Int, col: Int) : this(row.toLong(), col.toLong())

    operator fun plus(other: Point) = Point(row = row + other.row, col = col + other.col)
    operator fun minus(other: Point) = Point(row = row - other.row, col = col - other.col)
    operator fun times(scale: Long) = Point(row = row * scale, col = col * scale)

    fun distance0(): Long = distance(Zero)
    fun distance(other: Point): Long {
        val diff = (this - other)
        return abs(diff.row) + abs(diff.col)
    }

    fun left() = Point(row = -col, col = row)
    fun right() = Point(row = col, col = -row)

    companion object {
        val Zero = Point(0, 0)
        val Up = Point(-1, 0)
        val Left = Point(0, -1)
        val Right = Point(0, 1)
        val Down = Point(1, 0)
    }

    override fun toString(): String = "($row/$col)"

    fun facingToString(): String {
        return when (this) {
            Up -> "up"
            Left -> "left"
            Down -> "down"
            Right -> "right"
            else -> error("not a facing point")
        }
    }
}