package com.example.presences.models

data class ScheduleEvent(
    val day: String,
    val courseName: String,
    val time: String,
    val room: String,
    val teacherName: String
)
