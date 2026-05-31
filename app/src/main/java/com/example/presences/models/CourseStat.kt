package com.example.presences.models

data class CourseStat(
    val id: String,
    val courseName: String,
    val date: String,
    val time: String,
    val absentStudents: List<Student>
) {
    val absentCount: Int get() = absentStudents.size
}
