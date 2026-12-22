package com.example.recetarioapp.model.remote

import com.example.recetarioapp.model.dataClass.RecetaExplorada

fun MealDto.toRecetaExplorada() : RecetaExplorada? {

    if (strMeal == null) return null

    return RecetaExplorada (
        nombre = strMeal,
        categoria = strCategory?.ifBlank { null },
        pais = strCountry?.ifBlank { null },
        imagen = strMealThumb?.ifBlank { null },
        youtube = strYoutube?.ifBlank { null },
        pasos = strInstructions
            .orEmpty()
            .lines()
            .map { it.trim() }
            .map { it.replace(Regex("(?i)^step\\s*\\d+\\s*[-:.)]?\\s*"), "") }
            .map { it.replace(Regex("^\\d+\\s*[.)]\\s*"), "") }
            .filter { it.isNotBlank() }


    )
}