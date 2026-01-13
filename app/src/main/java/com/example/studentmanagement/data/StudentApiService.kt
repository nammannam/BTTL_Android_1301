package com.example.studentmanagement.data

import retrofit2.http.GET

interface StudentApiService {
    @GET("students")
    suspend fun getStudents(): List<Student>
}

