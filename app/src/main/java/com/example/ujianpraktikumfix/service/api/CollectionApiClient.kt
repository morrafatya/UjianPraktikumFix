package com.example.ujianpraktikumfix.service.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton Retrofit client untuk Collection API.
 */
object CollectionApiClient {
    private const val BASE_URL = "https://apimdpproject.vercel.app/" // ✅URL API Next.js

    val instance: CollectionApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CollectionApiService::class.java)
        }
}