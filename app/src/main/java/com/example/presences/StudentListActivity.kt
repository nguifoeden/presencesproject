package com.example.presences

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.presences.databinding.ActivityStudentListBinding
import com.example.presences.models.Student

class StudentListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStudentListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = StudentAdapter(DataManager.students, showAbsences = false)
    }
}
