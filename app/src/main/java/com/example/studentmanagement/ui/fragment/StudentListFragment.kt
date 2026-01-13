package com.example.studentmanagement.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.studentmanagement.data.Student
import com.example.studentmanagement.databinding.FragmentStudentListBinding
import com.example.studentmanagement.ui.adapter.StudentAdapter
import com.example.studentmanagement.viewmodel.StudentViewModel
import kotlinx.coroutines.launch

class StudentListFragment : Fragment() {

    private var _binding: FragmentStudentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StudentViewModel by activityViewModels()
    private lateinit var studentAdapter: StudentAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearchView()
        setupFab()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        studentAdapter = StudentAdapter { student ->
            navigateToDetail(student)
        }

        binding.recyclerViewStudents.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = studentAdapter
        }
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.searchStudents(newText ?: "")
                return true
            }
        })
    }

    private fun setupFab() {
        binding.fabRefresh.setOnClickListener {
            viewModel.loadStudents()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                // Update UI based on state
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                if (state.error != null) {
                    binding.errorLayout.visibility = View.VISIBLE
                    binding.textViewError.text = "Lỗi: ${state.error}"
                    binding.recyclerViewStudents.visibility = View.GONE
                    binding.textViewEmpty.visibility = View.GONE
                } else if (state.filteredStudents.isEmpty() && !state.isLoading) {
                    binding.textViewEmpty.visibility = View.VISIBLE
                    binding.recyclerViewStudents.visibility = View.GONE
                    binding.errorLayout.visibility = View.GONE
                } else {
                    binding.recyclerViewStudents.visibility = View.VISIBLE
                    binding.errorLayout.visibility = View.GONE
                    binding.textViewEmpty.visibility = View.GONE
                    studentAdapter.submitList(state.filteredStudents)
                }
            }
        }

        binding.buttonRetry.setOnClickListener {
            viewModel.loadStudents()
        }
    }

    private fun navigateToDetail(student: Student) {
        val fragment = StudentDetailFragment.newInstance(student)
        parentFragmentManager.beginTransaction()
            .replace(com.example.studentmanagement.R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = StudentListFragment()
    }
}

