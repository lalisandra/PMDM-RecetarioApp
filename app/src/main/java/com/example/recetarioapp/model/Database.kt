package com.example.recetarioapp.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recetarioapp.model.dao.InfoNutricionalDao
import com.example.recetarioapp.model.dao.MenuDiaDao
import com.example.recetarioapp.model.dao.MenuRecetaDao
import com.example.recetarioapp.model.dao.PasoRecetaDao
import com.example.recetarioapp.model.dao.RecetaDao
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.MenuReceta
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.entities.Receta

@Database(
    //Declaramos las tablas de la BBDD
    entities = [
        Receta:: class,
        InfoNutricional::class,
        PasoReceta::class,
        MenuDia::class,
        MenuReceta::class
    ],
    version = 3,
    exportSchema = false
)
abstract class RecetarioDatabase: RoomDatabase() {

    //Decalaramos los Daos
    abstract fun recetaDao(): RecetaDao
    abstract fun infoNutricionalDao(): InfoNutricionalDao
    abstract fun pasoRecetaDao(): PasoRecetaDao
    abstract fun menuDiaDao(): MenuDiaDao
    abstract fun menuRecetaDao(): MenuRecetaDao

    companion object {
        @Volatile
        private var INSTANCE: RecetarioDatabase? = null

        fun getDatabase(context: Context): RecetarioDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                RecetarioDatabase::class.java,
                "recetario.db")
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build()
                .also { INSTANCE = it }

        }
    }
}