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
            2L -> "Lunes"
            3L -> "Martes"
            4L -> "Miércoles"
            5L -> "Jueves"
            6L -> "Viernes"
            7L -> "Sábado"
            else -> "Domingo"
        }
}