package com.example.recetarioapp.model.dao

import androidx.room.Query
import androidx.room.Upsert
import com.example.recetarioapp.model.entities.MenuReceta
import com.example.recetarioapp.model.relations.RecetaEnMenu
import kotlinx.coroutines.flow.Flow

interface MenuRecetaDao {

    @Upsert
    suspend fun upsert(menuReceta: MenuReceta)

    @Query("DELETE FROM menu_receta WHERE recetaId = :recetaId AND momento = :momento")
    suspend fun delete(recetaId: Long, momento: String)

    @Query("""
        SELECT menu_receta.menuId, menu_receta.momento, receta.*
        FROM menu_receta
        INNER JOIN receta on menu_receta.recetaId = receta.id
        ORDER BY menu_receta.menuId, menu_receta.momento
        """)
    fun getMenuSemanal() : Flow<List<RecetaEnMenu>>
}