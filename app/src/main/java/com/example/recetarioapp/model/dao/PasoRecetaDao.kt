package com.example.recetarioapp.model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.recetarioapp.model.entities.PasoReceta

@Dao
interface PasoRecetaDao {

    @Insert
    suspend fun insertAll(pasos: List<PasoReceta>)

    @Query("DELETE FROM paso_receta WHERE recetaId = :recetaId")
    suspend fun deleteByRecetaId(recetaId: Long)
}