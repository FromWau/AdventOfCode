package practice

class Robo(pos: Point = Point.Zero, facing: Point = Point.Up) {
    var pos: Point = pos
        private set

    var facing: Point = facing
        private set

    val visitedCells: MutableSet<Point> = mutableSetOf(this.pos)
    val uniqueVisits: Int get() = visitedCells.size

    val lookingAt: Point get() = this.pos + this.facing

    fun move(n: Int): Robo = this.apply {
        pos += facing * n
        visitedCells += pos
    }

    fun left(): Robo = this.apply { facing = facing.left() }
    fun right(): Robo = this.apply { facing = facing.right() }
}