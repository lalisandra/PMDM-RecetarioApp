package com.example.recetarioapp.model.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.Receta

data class RecetaConInfo (

    @Embedded
    val receta: Receta,

    @Relation(
        parentColumn = "id",
        entityColumn = "recetaId"
    )
    val infoNutricional: InfoNutricional?

)