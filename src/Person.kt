open class Person(var name: String, var address: String) {
    override fun toString(): String = "$name($address)"
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
        private set
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        var i = 0
        while (i < courses.size) {
            println("${courses[i]}: ${grades[i]}")
            i++
        }
    }

    fun getAverageGrade(): Double {
        if (grades.size == 0) return 0.0
        var total = 0
        var i = 0
        while (i < grades.size) {
            total += grades[i]
            i++
        }
        return total.toDouble() / grades.size
    }

    override fun toString(): String = "Student: ${super.toString()}"
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
        private set
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        var i = 0
        while (i < courses.size) {
            if (courses[i] == course) return false
            i++
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        var i = 0
        while (i < courses.size) {
            if (courses[i] == course) {
                courses.removeAt(i)
                numCourses--
                return true
            }
            i++
        }
        return false
    }

    override fun toString(): String = "Teacher: ${super.toString()}"
}
