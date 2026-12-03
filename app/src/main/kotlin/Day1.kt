object Day1 {

    @Suppress("unused")
    val example = """
      57
      57
      55
      57
      76
      78
      57
      45
      43
      78
      43
      76
      43
      78
      57
      45
      57
      76
      43
      43
      76
      """.trimIndent()

    val input: String = Day1::class.java.getResource("day1.txt")!!.readText().trim()

    operator fun invoke() {
        println("Day 1")
        println("Task 1: ${task(false)}")
        println("Task 2: ${task(true)}")
    }

    fun task(least: Boolean): Int {
        val counts = input
            .lines()
            .map { it.trim().toInt() }
            .groupingBy { it }
            .eachCount()
            .entries

        val sorted =
            if (least) counts.sortedBy { it.value } else counts.sortedByDescending { it.value }

        return sorted
            .take(3)
            .map { entry -> entry.key }
            .reduce { acc, i -> acc * i }
    }
}
