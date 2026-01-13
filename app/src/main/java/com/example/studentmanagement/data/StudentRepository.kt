package com.example.studentmanagement.data

class StudentRepository {
    private val apiService = RetrofitClient.studentApiService

    suspend fun getStudents(): Result<List<Student>> {
        return try {
            val students = apiService.getStudents()
            Result.success(students)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

