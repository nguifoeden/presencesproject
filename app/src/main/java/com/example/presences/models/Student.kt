package com.example.presences.models

data class Student(
    val id: String,
    val name: String,
    val email: String,
    val absencesCount: Int,
    val imageUrl: String? = null
)
