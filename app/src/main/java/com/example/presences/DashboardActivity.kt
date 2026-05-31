package com.example.presences

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding
    private var userStatus: String? = "Étudiant"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadUserData()

        binding.studentsCard.setOnClickListener {
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
        }

        binding.profileCard.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        binding.statsCard.setOnClickListener {
            val intent = Intent(this, StatisticsActivity::class.java)
            startActivity(intent)
        }

        binding.coursesCard.setOnClickListener {
            if (userStatus == "Enseignant") {
                val intent = Intent(this, CourseListActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "L'étudiant ne peut accéder à ces fonctionnalités", Toast.LENGTH_SHORT).show()
            }
        }

        binding.reportsCard.setOnClickListener {
            if (userStatus == "Enseignant") {
                val intent = Intent(this, ReportActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "L'étudiant ne peut accéder à ces fonctionnalités", Toast.LENGTH_SHORT).show()
            }
        }

        binding.scheduleCard.setOnClickListener {
            val intent = Intent(this, ScheduleActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadUserData() {
        val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val userName = prefs.getString("user_name", "Utilisateur")
        userStatus = prefs.getString("user_status", "Étudiant")
        
        binding.welcomeText.text = "Salut, $userName"
        
        // Toutes les cartes restent visibles pour tout le monde
        binding.coursesCard.visibility = android.view.View.VISIBLE
        binding.reportsCard.visibility = android.view.View.VISIBLE
    }
}
