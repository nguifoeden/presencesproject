package com.example.presences

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.presences.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGetStarted.setOnClickListener {
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            
            if (prefs.contains("user_name")) {
                // Utilisateur déjà inscrit -> Direction Tableau de Bord
                startActivity(Intent(this, DashboardActivity::class.java))
            } else {
                // Premier passage -> Direction Connexion
                startActivity(Intent(this, LoginActivity::class.java))
            }
            // On finit la MainActivity pour ne pas revenir sur l'écran "Commencer" avec le bouton retour
            finish()
        }
    }
}
