package com.example.recetarioapp.model.DAOs

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.example.recetarioapp.model.Entities.Receta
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

    //Precarga de la BBDD
    @Query("SELECT COUNT(*) FROM receta")
    fun contarRecetas(): Int

    @Insert
    fun cargarDatabase(lista: List<Receta>)

}