package com.example.presences

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.presences.databinding.ItemScheduleBinding
import com.example.presences.models.ScheduleEvent

class ScheduleAdapter(private val events: List<ScheduleEvent>) :
    RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder>() {

    class ScheduleViewHolder(val binding: ItemScheduleBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleViewHolder {
        val binding = ItemScheduleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ScheduleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScheduleViewHolder, position: Int) {
        val event = events[position]
        val times = event.time.split(" - ")
        holder.binding.tvTimeStart.text = times[0]
        holder.binding.tvTimeEnd.text = times.getOrElse(1) { "" }
        holder.binding.tvCourseName.text = event.courseName
        holder.binding.tvRoomName.text = "Salle ${event.room}"
        holder.binding.tvTeacherName.text = "Prof. ${event.teacherName}"
    }

    override fun getItemCount() = events.size
}
