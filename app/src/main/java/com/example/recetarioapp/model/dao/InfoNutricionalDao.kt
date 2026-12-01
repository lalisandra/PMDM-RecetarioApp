package com.example.recetarioapp.model.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Upsert
import com.example.recetarioapp.model.entities.InfoNutricional

@Dao
interface InfoNutricionalDao {

    @Upsert
    suspend fun upsert(info: InfoNutricional)

    @Delete
    suspend fun delete (info: InfoNutricional)
}