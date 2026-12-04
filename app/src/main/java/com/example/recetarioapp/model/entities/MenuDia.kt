package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MenuDia(
    @PrimaryKey(autoGenerate = false)
    val nDia : Int,
){
    val dia : String
        get() = when(nDia){
            0 -> "Lunes"
            1 -> "Martes"
            2 -> "Miércoles"
            3 -> "Jueves"
            4 -> "Viernes"
            5 -> "Sábado"
            else -> "Domingo"
        }
}