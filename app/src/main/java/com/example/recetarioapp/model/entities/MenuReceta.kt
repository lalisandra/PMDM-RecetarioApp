package com.example.recetarioapp.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index


@Entity(
    tableName = "menu_receta",
    primaryKeys = [ "momento", "menuId" ],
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
    const val COMIDA = "comida"
    const val CENA = "cena"
}