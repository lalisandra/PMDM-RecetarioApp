package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "paso_receta",
    foreignKeys = [
        ForeignKey(
            entity = Receta::class,
            parentColumns = ["id"],
            childColumns = ["recetaId"],
            onDelete = ForeignKey.CASCADE //Al borrar la receta se borran sus pasos
        )
    ],
    indices = [ Index("recetaId") ]
)
data class PasoReceta (
    @PrimaryKey (autoGenerate = true)
    val id: Long = 0,
    val recetaId: Long,
    val orden: Int,
    val texto: String
)
