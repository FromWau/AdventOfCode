object Day2 {
    const val WAYPOINTS: String = "roygbv"

    val input: String
        get() {
            val file = Day2::class.java.getResource("day2.txt") ?: error("Not found day2")
            return file.readText().trim()
        }

    operator fun invoke() {
        println("Day 2")
        require(task1("obbvb") == 16)
        require(task1("roygbv") == 11)
        require(task1("vbgyor") == 30)
        require(task1("vvvvvv") == 35)

        println("Task1")
        val t1 = task1(input)
        println(t1)
        require(t1 == 3604)

        println("Task2")
        require(task2("rybryb") == 32)
        require(task2("vrvbvg") == 33)
        require(task2("groovyyoyo") == 55)
        require(task2("roygbvroygbvroygbv") == 103)
        val t2 = task2(input)
        println(t2)
        require(t2 == 5965)
    }

    fun task1(program: String): Int =
        program.fold(0) { idx: Int, step: Char -> idx + distance(idx, step) }

    fun task2(program: String): Int {
        var index = 0
        val stepsLeft = program.toMutableList()

        while (stepsLeft.isNotEmpty()) {
            val (distance, stepIndex) = stepsLeft
                .mapIndexed { idx: Int, step: Char -> distance(index, step) to idx }
                .maxBy { (distance, _) -> distance }

            index += distance
            stepsLeft.removeAt(stepIndex)
        }

        return index
    }

    fun distance(cursorAt: Int, step: Char): Int {
        var distance = 1

        while (true) {
            val next = WAYPOINTS[(distance + cursorAt) % WAYPOINTS.length]
            if (next == step) break

            distance++
        }

        return distance
    }
}
