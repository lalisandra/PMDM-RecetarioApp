package com.example.recetarioapp.model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.recetarioapp.model.entities.MenuDia
import kotlinx.coroutines.flow.Flow

@Dao
interface MenuDiaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(lista: List<MenuDia>)

    @Query("SELECT * FROM menu_dia ORDER BY nDia")
    fun getAll(): Flow<List<MenuDia>>

}