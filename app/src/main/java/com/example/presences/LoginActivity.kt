package com.example.presences

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rgLoginStatus.setOnCheckedChangeListener { _, checkedId ->
            binding.teacherCodeLayout.visibility = if (checkedId == R.id.rbLoginTeacher) {
                android.view.View.VISIBLE
            } else {
                android.view.View.GONE
            }
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.emailLayout.editText?.text.toString()
            val password = binding.passwordLayout.editText?.text.toString()
            val teacherCode = binding.teacherCodeLayout.editText?.text.toString()

            binding.emailLayout.error = null
            binding.passwordLayout.error = null
            binding.teacherCodeLayout.error = null

            if (email.isEmpty()) {
                binding.emailLayout.error = "L'email est obligatoire"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                binding.passwordLayout.error = "Le mot de passe est obligatoire"
                return@setOnClickListener
            }

            val isTeacher = binding.rbLoginTeacher.isChecked
            if (isTeacher && teacherCode != "teacherL1") {
                binding.teacherCodeLayout.error = "Code enseignant incorrect"
                return@setOnClickListener
            }

            // Vérification des identifiants stockés
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            val storedEmail = prefs.getString("user_email", null)
            val storedPassword = prefs.getString("user_password", null)

            if (storedEmail == null) {
                binding.emailLayout.error = "Aucun compte trouvé. Veuillez vous inscrire."
                return@setOnClickListener
            }

            if (email == storedEmail && password == storedPassword) {
                // Sauvegarder le rôle choisi pour la session
                val status = if (binding.rbLoginStudent.isChecked) "Étudiant" else "Enseignant"
                prefs.edit().putString("user_status", status).apply()

                // Identifiants corrects -> Direction Dashboard
                val intent = Intent(this, DashboardActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } else {
                // Identifiants incorrects
                binding.passwordLayout.error = "Email ou mot de passe incorrect"
            }
        }

        binding.tvSignupLink.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }
    }
}
