package com.example.recetarioapp.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recetarioapp.model.DAOs.RecetaDao
import com.example.recetarioapp.model.Entities.Receta

@Database(
    //Declaramos las tablas de la BBDD
    entities = [
        Receta:: class
    ],
    version = 1,
    exportSchema = false
)
abstract class RecetarioDatabase: RoomDatabase() {

    //Decalaramos los Daos
    abstract fun recetaDao(): RecetaDao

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