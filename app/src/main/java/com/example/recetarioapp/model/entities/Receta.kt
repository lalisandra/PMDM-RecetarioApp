package com.example.recetarioapp.model.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

object Dificultad {
    const val FACIL = "Fácil"
    const val MEDIA = "Media"
    const val DIFICIL = "Difícil"
}

@Entity(tableName = "receta")
data class Receta (

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    @ColumnInfo(name = "tiempo_min")
    val tiempo: Int,
    val dificultad: String,
    val descripcion: String

)