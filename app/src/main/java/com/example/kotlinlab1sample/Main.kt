package com.example.kotlinlab1sample

import java.util.Scanner

val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>()
val scanner = Scanner(System.`in`)

fun main() {
    while (true) {
        displayMenu()
        print("Choose an option (1-7): ")
        when (scanner.nextLine()) {
            "1" -> registerStudent()
            "2" -> createCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7" -> {
                println("Thanks for using the system. Goodbye!")
                return
            }
            else -> println("Invalid selection. Please try again.")
        }
        println()
    }
}

/* ------------------ MENU ------------------ */
fun displayMenu() {
    println("\n=== Student & Course Management System ===")
    println("1. Add New Student")
    println("2. Add New Course")
    println("3. Enroll Student into Course")
    println("4. Show Students of a Course")
    println("5. Show All Students")
    println("6. Show All Courses")
    println("7. Exit Program")
}

/* ------------------ STUDENTS ------------------ */
fun registerStudent() {
    println("---------- STUDENT REGISTRATION ----------")
    print("Student ID: ")
    val id = scanner.nextLine()
    print("Student Name: ")
    val name = scanner.nextLine()
    print("Email (optional): ")
    val emailInput = scanner.nextLine().ifBlank { null }
    print("Major: ")
    val major = scanner.nextLine()

    students.add(Student(id, name, emailInput, major))
    println("Student $name added successfully.")
}

fun viewAllStudents() {
    println("---------- Listing All Students ----------")
    if (students.isEmpty()) {
        println("No students found.")
    } else {
        students.forEachIndexed { index, student ->
            println("${index + 1}. ID: ${student.id}, Name: ${student.name}, Major: ${student.major}, Email: ${student.email ?: "N/A"}")
        }
    }
}

/* ------------------ COURSES ------------------ */
fun createCourse() {
    println("---------- NEW COURSE ----------")
    print("Course ID: ")
    val courseId = scanner.nextLine()
    print("Course Name: ")
    val courseName = scanner.nextLine()

    print("Credits: ")
    val courseCreditScore = scanner.nextLine().toIntOrNull()
    if (courseCreditScore == null) {
        println("Please enter a valid numeric value for credits.")
        return
    }

    courses.add(Course(courseId = courseId, courseName = courseName, credits = courseCreditScore))
    println("Course $courseName created successfully.")
}

fun viewAllCourses() {
    println("---------- Listing All Courses ----------")
    if (courses.isEmpty()) {
        println("No courses available.")
    } else {
        courses.forEach { course ->
            val enrolledCount = enrollments.count { it.courseId == course.courseId }
            println("ID: ${course.courseId}, Name: ${course.courseName}, Credits: ${course.credits}, Enrolled: $enrolledCount")
        }
    }
}

/* ------------------ ENROLLMENTS ------------------ */
fun enrollStudentInCourse() {
    println("---------- ENROLL STUDENT ----------")
    print("Enter Student ID: ")
    val studentId = scanner.nextLine()
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()

    val student = students.find { it.id == studentId }
    val course = courses.find { it.courseId == courseId }

    if (student != null && course != null) {
        val isAlreadyEnrolled = enrollments.any { it.studentId == studentId && it.courseId == courseId }

        if (isAlreadyEnrolled) {
            println("${student.name} is already enrolled in ${course.courseName}.")
        } else {
            enrollments.add(Enrollment(studentId, courseId))
            println("${student.name} successfully enrolled in ${course.courseName}.")
        }
    } else {
        println("Student or Course not found.")
    }
}

fun viewCourseStudents() {
    println("---------- STUDENTS IN COURSE ----------")
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()

    val course = courses.find { it.courseId == courseId }
    if (course == null) {
        println("Course ID $courseId not found.")
        return
    }

    val courseEnrollments = enrollments.filter { it.courseId == courseId }
    if (courseEnrollments.isEmpty()) {
        println("No students enrolled in ${course.courseName}.")
        return
    }

    println("+++ Enrolled Students in ${course.courseName}:")
    courseEnrollments.forEach { enrollment ->
        val student = students.find { it.id == enrollment.studentId }
        student?.let {
            println("- ${it.id}: Name = ${it.name}, Major = ${it.major}, Email = ${it.email ?: "N/A"}")
        }
    }
}
