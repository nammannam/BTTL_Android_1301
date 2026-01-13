package com.example.studentmanagement.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://lebavui.io.vn/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val studentApiService: StudentApiService by lazy {
        retrofit.create(StudentApiService::class.java)
    }
}

