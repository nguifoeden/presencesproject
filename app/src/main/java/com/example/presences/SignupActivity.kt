package com.example.presences

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rgStatus.setOnCheckedChangeListener { _, checkedId ->
            binding.teacherCodeLayout.visibility = if (checkedId == R.id.rbTeacher) {
                android.view.View.VISIBLE
            } else {
                android.view.View.GONE
            }
        }

        binding.btnSignup.setOnClickListener {
            val name = binding.nameLayout.editText?.text.toString()
            val email = binding.emailLayout.editText?.text.toString()
            val password = binding.passwordLayout.editText?.text.toString()
            val teacherCode = binding.teacherCodeLayout.editText?.text.toString()

            binding.nameLayout.error = null
            binding.emailLayout.error = null
            binding.passwordLayout.error = null
            binding.teacherCodeLayout.error = null
            
            if (name.isEmpty()) {
                binding.nameLayout.error = "Le nom est obligatoire"
                return@setOnClickListener
            }
            if (email.isEmpty()) {
                binding.emailLayout.error = "L'email est obligatoire"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                binding.passwordLayout.error = "Le mot de passe est obligatoire"
                return@setOnClickListener
            }

            // Récupérer le statut
            val isTeacher = binding.rbTeacher.isChecked
            val status = if (isTeacher) "Enseignant" else "Étudiant"

            if (isTeacher && teacherCode != "teacherL1") {
                binding.teacherCodeLayout.error = "Code enseignant incorrect"
                return@setOnClickListener
            }

            // Sauvegarder les infos localement
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            prefs.edit().apply {
                putString("user_name", name)
                putString("user_email", email)
                putString("user_password", password)
                putString("user_status", status)
                apply()
            }

            Toast.makeText(this, "Compte créé avec succès !", Toast.LENGTH_SHORT).show()
            
            // Rediriger vers le Dashboard
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        binding.tvLoginLink.setOnClickListener {
            finish()
        }
    }
}
