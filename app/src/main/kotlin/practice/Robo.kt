package practice

class Robo(var pos: Point = Point.Zero, var facing: Point = Point.Up) {
    val visitedCells: MutableSet<Point> = mutableSetOf(this.pos)
    val uniqueVisits: Int get() = visitedCells.size

    val lookingAt: Point get() = this.pos + this.facing

    fun move(n: Long = 1): Robo = this.apply {
        pos += facing * n
        visitedCells += pos
    }

    fun left(n: Long = 1): Robo = this.apply {
        repeat((n % 4).toInt()) { facing = facing.left() }
    }

    fun right(n: Long = 1): Robo = this.apply {
        repeat((n % 4).toInt()) { facing = facing.right() }
    }

    override fun toString(): String = "Robo($pos ${facing.facingToString()})"
}