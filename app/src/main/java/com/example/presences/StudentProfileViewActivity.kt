package com.example.presences

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivityStudentProfileViewBinding

class StudentProfileViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStudentProfileViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentProfileViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        val name = intent.getStringExtra("student_name") ?: "Étudiant"
        val email = intent.getStringExtra("student_email") ?: ""
        val absences = intent.getIntExtra("student_absences", 0)

        binding.tvStudentName.text = name
        binding.tvStudentEmail.text = email
        binding.tvAbsenceCount.text = absences.toString()
    }
}
