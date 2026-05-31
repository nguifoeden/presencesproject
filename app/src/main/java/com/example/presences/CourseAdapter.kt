package com.example.presences

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.presences.databinding.ItemCourseBinding
import com.example.presences.models.Course

class CourseAdapter(private val courses: List<Course>) :
    RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(val binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courses[position]
        holder.binding.courseName.text = course.name
        holder.binding.courseDetails.text = "Salle ${course.room} | ${course.time}"
        holder.binding.courseDate.text = course.date

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, AttendanceMarkingActivity::class.java)
            intent.putExtra("course_id", course.id)
            intent.putExtra("course_name", course.name)
            intent.putExtra("course_room", course.room)
            intent.putExtra("course_time", course.time)
            intent.putExtra("course_date", course.date)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = courses.size
}
