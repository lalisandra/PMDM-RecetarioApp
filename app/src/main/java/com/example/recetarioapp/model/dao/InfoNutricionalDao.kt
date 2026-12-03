package com.example.recetarioapp.model.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.recetarioapp.model.entities.InfoNutricional

@Dao
interface InfoNutricionalDao {

    @Upsert
    suspend fun upsert(info: InfoNutricional) : Long

    @Query("DELETE FROM info_nutricional WHERE recetaId == :recetaId")
    suspend fun deleteByRecetaId(recetaId: Long)

}