package com.example.studentmanagement.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.studentmanagement.R
import com.example.studentmanagement.data.Student
import com.example.studentmanagement.databinding.FragmentStudentDetailBinding
import com.google.gson.Gson

class StudentDetailFragment : Fragment() {

    private var _binding: FragmentStudentDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var student: Student

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            val studentJson = it.getString(ARG_STUDENT)
            student = Gson().fromJson(studentJson, Student::class.java)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        displayStudentDetails()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun displayStudentDetails() {
        binding.textViewDetailName.text = student.hoten
        binding.textViewDetailMSSV.text = student.mssv
        binding.textViewDetailBirthday.text = formatDate(student.ngaysinh)
        binding.textViewDetailEmail.text = student.email

        // Load thumbnail using Glide
        val baseUrl = "https://lebavui.io.vn"
        val thumbnail = student.thumbnail // Create local immutable copy

        if (!thumbnail.isNullOrEmpty()) {
            val thumbnailUrl = if (thumbnail.startsWith("/")) {
                baseUrl + thumbnail
            } else {
                thumbnail
            }

            Glide.with(this)
                .load(thumbnailUrl)
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .circleCrop()
                .into(binding.imageViewDetailThumbnail)
        } else {
            // If thumbnail is null or empty, just show the placeholder
            Glide.with(this)
                .load(R.drawable.ic_launcher_foreground)
                .circleCrop()
                .into(binding.imageViewDetailThumbnail)
        }
    }

    private fun formatDate(dateString: String): String {
        return try {
            // Format from "2003-06-02" to "02/06/2003"
            val parts = dateString.split("-")
            if (parts.size == 3) {
                "${parts[2]}/${parts[1]}/${parts[0]}"
            } else {
                dateString
            }
        } catch (e: Exception) {
            dateString
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_STUDENT = "student"

        fun newInstance(student: Student): StudentDetailFragment {
            return StudentDetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_STUDENT, Gson().toJson(student))
                }
            }
        }
    }
}
