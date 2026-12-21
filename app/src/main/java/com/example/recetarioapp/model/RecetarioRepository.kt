package com.example.recetarioapp.model

import androidx.room.withTransaction
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.MenuReceta
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.relations.RecetaCompleta
import com.example.recetarioapp.model.relations.RecetaEnMenu
import kotlinx.coroutines.flow.Flow

class RecetarioRepository (
    private val database: RecetarioDatabase
) {

    private val recetaDao = database.recetaDao()
    private val infoDao = database.infoNutricionalDao()
    private val pasosDao = database.pasoRecetaDao()
    private val menuDiaDao = database.menuDiaDao()
    private val menuRecetaDao = database.menuRecetaDao()

    //Lecturas
    fun getAllRecetas(): Flow<List<Receta>> = recetaDao.getAll()
    fun getAllMenuDia(): Flow<List<MenuDia>> = menuDiaDao.getAll()
    fun getMenuSemanal(): Flow<List<RecetaEnMenu>> = menuRecetaDao.getMenuSemanal()
    fun getRecetaCompletaById(recetaId: Long): Flow<RecetaCompleta?> = recetaDao.getRecetaCompleta(recetaId)

    //Escrituras
    suspend fun deleteRecetaById(recetaId: Long) { recetaDao.deleteById(recetaId) }
    suspend fun asignarRecetaMenu(dia: Long, momento: String, recetaId: Long) {
        menuRecetaDao.asignarReceta(
            MenuReceta(
                menuId = dia,
                momento = momento,
                recetaId = recetaId
            )
        )
    }
    suspend fun quitarRecetaMenu(dia: Long, momento: String) {
        menuRecetaDao.quitarReceta(
            menuId = dia,
            momento = momento
        )
    }
    suspend fun guardarRecetaCompleta (receta: Receta, info: InfoNutricional?, pasos: List<String>): Long {
        return database.withTransaction { //Esto hace que todas las operaciones sean en bloque, si una falla a mitad se deshace lo anterior, devuelve el valor id

            val id = if (receta.id == 0L) {
                recetaDao.insert(receta)
            } else {
                recetaDao.update(receta)
                receta.id
            }

            if (info == null) {
                infoDao.deleteByRecetaId(id)
            }
            else {
                infoDao.upsert(info.copy(recetaId = id))
            }

            pasosDao.deleteByRecetaId(id)
            pasosDao.insertAll(
                pasos.mapIndexed { index, texto ->
                    PasoReceta(
                        recetaId =  id,
                        orden = index,
                        texto = texto
                    )
                }
            )
            id
        }
    }

    //PrecargaBD
    suspend fun precargaSiBDVacia () {
        if (recetaDao.contarRecetas() == 0) {
            database.withTransaction {
                //Insertar las recetas con sus infoNutricional y sus pasos
                DatosPrecarga.recetas.forEach { (receta, info, pasos) ->
                    val id = recetaDao.insert(receta)
                    info?.let { infoDao.upsert(it.copy(recetaId = id)) }
                    pasosDao.insertAll(
                        pasos.mapIndexed { index, texto ->
                            PasoReceta(recetaId = id, orden = index, texto = texto)
                        }
                    )
                }

                //Insertar los 7 menuDia
                menuDiaDao.insertAll((1L..7L).map { MenuDia(it) })
            }
        }
    }


}