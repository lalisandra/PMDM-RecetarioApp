package com.example.recetarioapp.model.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.relations.RecetaConInfo
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetaDao {

    @Query("SELECT * FROM receta ORDER BY nombre")
    fun getAll(): Flow<List<Receta>>

    @Query("SELECT * FROM receta WHERE id = :id")
    fun getById(id: Long): Flow<Receta?>

    @Insert
    suspend fun insert(receta: Receta): Long

    @Upsert
    suspend fun upsert(receta: Receta)

    @Delete
    suspend fun delete(receta: Receta)

    @Query("DELETE FROM receta WHERE id = :id")
    suspend fun deleteById(id: Long)

    // Receta con Info ===============================
    @Transaction
    @Query("SELECT * FROM receta WHERE id = :id")
    fun getRecetaInfo(id: Long): Flow<RecetaConInfo?>

    @Upsert
    suspend fun upsert(info: InfoNutricional)

    @Delete
    suspend fun delete (info: InfoNutricional)

    //Precarga de la BBDD ===============================
    @Query("SELECT COUNT(*) FROM receta")
    suspend fun contarRecetas(): Int

    @Insert
    suspend fun cargarDatabase(lista: List<Receta>)

}