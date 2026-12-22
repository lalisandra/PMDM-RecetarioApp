package com.example.recetarioapp.model.remote

import kotlinx.serialization.Serializable

@Serializable
data class MealsResponseDto(
    val meals : List<MealDto>? = null
)
@Serializable
data class MealDto(
    val strMeal: String? = null,
    val strInstructions: String? = null,
    val strCategory: String? = null,
    val strCountry: String? = null,
    val strMealThumb: String? = null,
    val strYoutube: String? = null
)
