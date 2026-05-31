package com.example.presences

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadProfileData()

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnSave.setOnClickListener {
            val newName = binding.etName.text.toString()
            val newEmail = binding.etEmail.text.toString()
            
            if (newName.isNotEmpty() && newEmail.isNotEmpty()) {
                val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
                prefs.edit().apply {
                    putString("user_name", newName)
                    putString("user_email", newEmail)
                    apply()
                }
                Toast.makeText(this, "Profil mis à jour !", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Les champs ne peuvent pas être vides", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnLogout.setOnClickListener {
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            prefs.edit().clear().apply() // Efface toutes les données (nom, etc.)
            
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun loadProfileData() {
        val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val userName = prefs.getString("user_name", "")
        val userEmail = prefs.getString("user_email", "")
        val userStatus = prefs.getString("user_status", "Étudiant")
        
        binding.etName.setText(userName)
        binding.etEmail.setText(userEmail)
        binding.tvProfileStatus.text = "Statut : $userStatus"
    }
}
