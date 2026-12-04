package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    primaryKeys = [ "recetaId", "menuId" ],
    foreignKeys = [
        ForeignKey(
            entity = Receta::class,
            parentColumns = ["id"],
            childColumns = ["recetaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MenuDia::class,
            parentColumns = ["nDia"],
            childColumns = ["menuId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [ Index("recetaId") ]
)
data class MenuReceta (

    val recetaId: Long,
    val menuId: Long,

    val momento: String
)

object Momento {
    val COMIDA = "comida"
    val CENA = "cena"
}