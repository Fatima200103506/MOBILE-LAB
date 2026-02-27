fun main() {
    val students = listOf(
        Student(1, "Ali", "Khan", 20).apply { addGrade(80); addGrade(70); addGrade(90) },
        Student(2, "Sara", "Lee", 19).apply { addGrade(50); addGrade(60) },
        Student(3, "John", "Doe", 20).apply { addGrade(95); addGrade(100) }
    )

    println(students[0].fullName)
    println(students[0].averageGrade())
    println(students[0].isPassing())

    topStudent(students)?.let { println("Top student: ${it.fullName} with avg ${it.averageGrade()}") }

    println("Passing students:")
    passingStudents(students).forEach { println(it.fullName) }

    println("Students grouped by age:")
    groupByAge(students).forEach { (age, group) ->
        println("Age $age:")
        group.forEach { println("  ${it.fullName}") }
    }


    println("\nCheck normalizeName:")
    println(normalizeName("  ali  ")) // Ali
    println(normalizeName(null))      // Unknown
    println(normalizeName(""))        // Unknown
    println(normalizeName("BOB"))     // Bob

    val config = defaultConfig()
    printConfig(config)


    println("\n--- Banking System Demo ---")

    val acc1 = Account("A001", "Alice", 1000.0).apply { deposit(500.0) }
    val acc2 = Account("A002", "Bob", 500.0)

    acc1.transferTo(acc2, 200.0)
    acc2.withdraw(100.0)

    printStatement(acc1)
    printStatement(acc2)

    println("\nTotal spent by ${acc1.owner}: ${totalSpent(acc1)}")
    println("Total spent by ${acc2.owner}: ${totalSpent(acc2)}")
}
