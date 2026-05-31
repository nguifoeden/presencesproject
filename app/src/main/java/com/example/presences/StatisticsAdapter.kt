package com.example.presences

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.presences.databinding.ItemStatBinding
import com.example.presences.models.CourseStat

class StatisticsAdapter(private val stats: List<CourseStat>) :
    RecyclerView.Adapter<StatisticsAdapter.StatViewHolder>() {

    class StatViewHolder(val binding: ItemStatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatViewHolder {
        val binding = ItemStatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StatViewHolder, position: Int) {
        val stat = stats[position]
        holder.binding.tvStatCourse.text = stat.courseName
        holder.binding.tvStatDate.text = stat.date
        holder.binding.tvStatTime.text = stat.time
        holder.binding.tvStatAbsents.text = "Étudiants absents : ${stat.absentCount}"

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, AbsentStudentsActivity::class.java)
            intent.putExtra("course_stat_id", stat.id)
            intent.putExtra("course_name", stat.courseName)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = stats.size
}
