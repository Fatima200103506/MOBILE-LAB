fun topStudent(students: List<Student>): Student? {
    return students.maxByOrNull { it.averageGrade() }
}

fun passingStudents(students: List<Student>): List<Student> {
    return students.filter { it.isPassing() }
}

fun groupByAge(students: List<Student>): Map<Int, List<Student>> {
    return students.groupBy { it.age }
}