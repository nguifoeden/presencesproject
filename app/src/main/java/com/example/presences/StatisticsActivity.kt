package com.example.presences

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.presences.databinding.ActivityStatisticsBinding

class StatisticsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStatisticsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStatisticsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        binding.rvStatistics.layoutManager = LinearLayoutManager(this)
        binding.rvStatistics.adapter = StatisticsAdapter(DataManager.courseStats)
    }
}
