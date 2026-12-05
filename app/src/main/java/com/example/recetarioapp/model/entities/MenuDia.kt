package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "menu_dia"
)
data class MenuDia(
    @PrimaryKey(autoGenerate = false)
    val nDia : Long,
){
    val dia : String
        get() = when(nDia){
            1L -> "Lunes"
            2L -> "Martes"
            3L -> "Miércoles"
            4L -> "Jueves"
            5L -> "Viernes"
            6L -> "Sábado"
            else -> "Domingo"
        }
}