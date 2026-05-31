package com.example.presences

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.view.View
import com.example.presences.databinding.ItemStudentBinding
import com.example.presences.models.Student

class StudentAdapter(
    private val students: List<Student>,
    private val showAbsences: Boolean = true
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(val binding: ItemStudentBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.binding.studentName.text = student.name
        holder.binding.studentEmail.text = student.email
        
        if (showAbsences) {
            holder.binding.absenceBadge.visibility = View.VISIBLE
            holder.binding.absenceBadge.text = "${student.absencesCount} abs."
        } else {
            holder.binding.absenceBadge.visibility = View.GONE
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, StudentProfileViewActivity::class.java)
            intent.putExtra("student_name", student.name)
            intent.putExtra("student_email", student.email)
            intent.putExtra("student_absences", student.absencesCount)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = students.size
}
