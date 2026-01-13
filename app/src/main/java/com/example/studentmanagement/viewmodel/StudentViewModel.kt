package com.example.studentmanagement.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentmanagement.data.Student
import com.example.studentmanagement.data.StudentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class StudentUiState(
    val students: List<Student> = emptyList(),
    val filteredStudents: List<Student> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = ""
)

class StudentViewModel : ViewModel() {
    private val repository = StudentRepository()

    private val _uiState = MutableStateFlow(StudentUiState())
    val uiState: StateFlow<StudentUiState> = _uiState.asStateFlow()

    init {
        loadStudents()
    }

    fun loadStudents() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            repository.getStudents()
                .onSuccess { students ->
                    _uiState.value = _uiState.value.copy(
                        students = students,
                        filteredStudents = students,
                        isLoading = false
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Unknown error occurred"
                    )
                }
        }
    }

    fun searchStudents(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)

        val filtered = if (query.isBlank()) {
            _uiState.value.students
        } else {
            _uiState.value.students.filter { student ->
                student.hoten.contains(query, ignoreCase = true) ||
                student.mssv.contains(query, ignoreCase = true)
            }
        }

        _uiState.value = _uiState.value.copy(filteredStudents = filtered)
    }
}

