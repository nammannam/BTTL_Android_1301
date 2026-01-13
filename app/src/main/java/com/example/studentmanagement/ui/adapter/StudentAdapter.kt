package com.example.studentmanagement.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.studentmanagement.R
import com.example.studentmanagement.data.Student
import com.example.studentmanagement.databinding.ItemStudentBinding

class StudentAdapter(
    private val onStudentClick: (Student) -> Unit
) : ListAdapter<Student, StudentAdapter.StudentViewHolder>(StudentDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StudentViewHolder(binding, onStudentClick)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class StudentViewHolder(
        private val binding: ItemStudentBinding,
        private val onStudentClick: (Student) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(student: Student) {
            binding.textViewName.text = student.hoten
            binding.textViewMSSV.text = "MSSV: ${student.mssv}"

            // Load thumbnail using Glide
            val baseUrl = "https://lebavui.io.vn"
            val thumbnail = student.thumbnail // Create local immutable copy

            if (!thumbnail.isNullOrEmpty()) {
                val thumbnailUrl = if (thumbnail.startsWith("/")) {
                    baseUrl + thumbnail
                } else {
                    thumbnail
                }

                Glide.with(binding.imageViewThumbnail.context)
                    .load(thumbnailUrl)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .circleCrop()
                    .into(binding.imageViewThumbnail)
            } else {
                // If thumbnail is null or empty, just show the placeholder
                Glide.with(binding.imageViewThumbnail.context)
                    .load(R.drawable.ic_launcher_foreground)
                    .circleCrop()
                    .into(binding.imageViewThumbnail)
            }

            binding.root.setOnClickListener {
                onStudentClick(student)
            }
        }
    }

    private class StudentDiffCallback : DiffUtil.ItemCallback<Student>() {
        override fun areItemsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem == newItem
        }
    }
}
