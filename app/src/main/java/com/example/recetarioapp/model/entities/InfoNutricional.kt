package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "info_nutricional",
    foreignKeys = [
        ForeignKey(
            entity = Receta::class,
            parentColumns = ["id"],
            childColumns = ["recetaId"],
            onDelete = ForeignKey.CASCADE //Al borrar la receta se borra su infoNutricional
        )
    ]
)
data class InfoNutricional(

    @PrimaryKey(autoGenerate = false)
    val recetaId: Long,
    val calorias: Double?,
    val proteinas: Double?,
    val grasas: Double?,
    val hidratos: Double?,

)