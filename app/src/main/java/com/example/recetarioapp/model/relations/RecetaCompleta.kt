package com.example.recetarioapp.model.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.entities.Receta

data class RecetaCompleta (

    @Embedded
    val receta: Receta,

    @Relation(
        parentColumn = "id",
        entityColumn = "recetaId"
    )
    val infoNutricional: InfoNutricional?,

    @Relation(
        parentColumn = "id",
        entityColumn = "recetaId"
    )
    val pasos: List<PasoReceta>

)