package com.example.studentmanagement.data

import com.google.gson.annotations.SerializedName

data class Student(
    @SerializedName("id")
    val id: Int,

    @SerializedName("mssv")
    val mssv: String,

    @SerializedName("hoten")
    val hoten: String,

    @SerializedName("ngaysinh")
    val ngaysinh: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("thumbnail")
    val thumbnail: String?,

    @SerializedName("created_at")
    val createdAt: String?,

    @SerializedName("updated_at")
    val updatedAt: String?
)

