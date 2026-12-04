package practice

import kotlin.math.abs
import kotlin.math.sign

data class Point(val row: Int, val col: Int) {
    operator fun plus(other: Point) = Point(row = row + other.row, col = col + other.col)
    operator fun minus(other: Point) = Point(row = row - other.row, col = col - other.col)
    operator fun times(scale: Int) = Point(row = row * scale, col = col * scale)

    fun distance0(): Int = distance(Zero)
    fun distance(other: Point): Int {
        val diff = (this - other)
        return abs(diff.row) + abs(diff.col)
    }

    fun left() = Point(row = -col, col = row)
    fun right() = Point(row = col, col = -row)
    fun normalise() = Point(row = row.sign, col = col.sign)

    companion object {
        val Zero = Point(0, 0)
        val Up = Point(-1, 0)
        val Left = Point(0, -1)
        val Right = Point(0, 1)
        val Down = Point(1, 0)
    }
}