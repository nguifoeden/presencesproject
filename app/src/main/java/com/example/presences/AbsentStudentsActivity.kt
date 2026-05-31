package com.example.presences

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.presences.databinding.ActivityAbsentStudentsBinding

class AbsentStudentsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAbsentStudentsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAbsentStudentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val statId = intent.getStringExtra("course_stat_id")
        val courseName = intent.getStringExtra("course_name") ?: "Cours"

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.tvCourseHeader.text = "Absents pour : $courseName"

        val stat = DataManager.courseStats.find { it.id == statId }
        val absentStudents = stat?.absentStudents ?: emptyList()

        binding.rvAbsentStudents.layoutManager = LinearLayoutManager(this)
        // On affiche les absences (car c'est la liste des absents)
        binding.rvAbsentStudents.adapter = StudentAdapter(absentStudents, showAbsences = true)

        binding.btnNotifyAll.setOnClickListener {
            if (absentStudents.isNotEmpty()) {
                Toast.makeText(this, "Notification envoyée aux ${absentStudents.size} étudiants absents de ce cours", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Aucun absent à notifier", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
