package com.example.presences

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.presences.databinding.ItemStudentAttendanceBinding
import com.example.presences.models.Student

class AttendanceMarkingAdapter(private val students: List<Student>) :
    RecyclerView.Adapter<AttendanceMarkingAdapter.AttendanceViewHolder>() {

    // On stocke l'état des présences
    val attendanceMap = mutableMapOf<String, Boolean>().apply {
        students.forEach { put(it.id, true) } // Présent par défaut
    }

    class AttendanceViewHolder(val binding: ItemStudentAttendanceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceViewHolder {
        val binding = ItemStudentAttendanceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AttendanceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AttendanceViewHolder, position: Int) {
        val student = students[position]
        holder.binding.studentName.text = student.name
        holder.binding.switchPresence.isChecked = attendanceMap[student.id] ?: true
        
        holder.binding.switchPresence.setOnCheckedChangeListener { _, isChecked ->
            attendanceMap[student.id] = isChecked
            holder.binding.switchPresence.text = if (isChecked) "Présent" else "Absent"
        }
        
        holder.binding.switchPresence.text = if (holder.binding.switchPresence.isChecked) "Présent" else "Absent"
    }

    override fun getItemCount() = students.size
}
