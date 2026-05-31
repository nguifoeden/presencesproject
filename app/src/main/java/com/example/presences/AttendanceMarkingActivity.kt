package com.example.presences

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.presences.databinding.ActivityAttendanceMarkingBinding

class AttendanceMarkingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAttendanceMarkingBinding
    private lateinit var adapter: AttendanceMarkingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendanceMarkingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val courseName = intent.getStringExtra("course_name") ?: "Cours"
        val courseRoom = intent.getStringExtra("course_room") ?: ""
        val courseTime = intent.getStringExtra("course_time") ?: ""
        val courseDate = intent.getStringExtra("course_date") ?: ""

        binding.toolbar.title = "Appel : $courseName"
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.courseTitle.text = "Cours : $courseName"
        binding.tvDate.text = "Date: $courseDate"
        binding.tvTime.text = "Heure: $courseTime"
        binding.tvRoom.text = "Salle: $courseRoom"

        setupRecyclerView()

        binding.btnSubmitAttendance.setOnClickListener {
            // Mise à jour réelle du compteur d'absences dans le DataManager
            adapter.attendanceMap.forEach { (studentId, isPresent) ->
                if (!isPresent) {
                    val index = DataManager.students.indexOfFirst { it.id == studentId }
                    if (index != -1) {
                        val student = DataManager.students[index]
                        // On crée une copie de l'étudiant avec 1 absence de plus
                        DataManager.students[index] = student.copy(absencesCount = student.absencesCount + 1)
                    }
                }
            }
            Toast.makeText(this, "Présences enregistrées pour $courseName !", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupRecyclerView() {
        adapter = AttendanceMarkingAdapter(DataManager.students)
        binding.rvMarkAttendance.layoutManager = LinearLayoutManager(this)
        binding.rvMarkAttendance.adapter = adapter
    }
}
