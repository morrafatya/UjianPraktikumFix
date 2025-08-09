package com.example.ujianpraktikumfix.model.request

data class UpdateProfileRequest(
    val nm_lengkap: String,
    val email: String,
    val username: String,
    val foto: String?=null
)