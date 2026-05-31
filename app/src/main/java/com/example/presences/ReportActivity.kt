package com.example.presences

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.presences.databinding.ActivityReportBinding

class ReportActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.rvReports.layoutManager = LinearLayoutManager(this)
        // On trie par nombre d'absences pour que le rapport soit utile
        val sortedStudents = DataManager.students.sortedByDescending { it.absencesCount }
        binding.rvReports.adapter = StudentAdapter(sortedStudents)
    }
}
