class Student(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val grades: MutableList<Int> = mutableListOf()
) {

    val fullName: String
        get() = "$firstName $lastName"

    fun addGrade(grade: Int) {
        if (grade !in 0..100) {
            println("Invalid grade: $grade")
            return
        }

        grades.add(grade)
        grades.also {
            println("Added grade $grade to $fullName")
        }
    }

    fun averageGrade(): Double {
        return if (grades.isEmpty()) 0.0 else grades.average()
    }

    fun isPassing(): Boolean {
        return averageGrade() >= 60
    }
} 