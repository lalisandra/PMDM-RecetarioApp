package com.example.recetarioapp.model.relations

import androidx.room.Embedded
import com.example.recetarioapp.model.entities.Receta

data class RecetaEnMenu (
    val menuId: Long,
    val momento: String,
    @Embedded
    val receta: Receta
)