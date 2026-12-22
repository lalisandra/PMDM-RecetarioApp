package com.example.recetarioapp.model.remote

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object MealApi {

    private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"

    private val json = Json { ignoreUnknownKeys = true }

    val service: MealApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(MealApiService::class.java)
    }

}

