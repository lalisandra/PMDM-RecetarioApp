package com.example.recetarioapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.recetarioapp.model.DatosPrecarga
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.RecetarioDatabase.Companion.getDatabase
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.MenuReceta
import com.example.recetarioapp.model.entities.Momento
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.relations.RecetaCompleta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecetarioViewModel (application: Application): AndroidViewModel(application) {

    private val database = getDatabase(application)
    private val recetaDao = database.recetaDao()
    private val infoDao = database.infoNutricionalDao()
    private val pasosDao = database.pasoRecetaDao()
    private val menuDiaDao = database.menuDiaDao()
    private val menuRecetaDao = database.menuRecetaDao()

    val listaRecetas = recetaDao.getAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val menuSemanal = combine(
        menuDiaDao.getAll(),
        menuRecetaDao.getMenuSemanal()) { dias, huecos ->

            dias.map { dia ->
                MenuDiaUI(
                    menuDia = dia,
                    comida = huecos.find { it.menuId == dia.nDia && it.momento == Momento.COMIDA  }?.receta,
                    cena = huecos.find { it.menuId == dia.nDia && it.momento == Momento.CENA  }?.receta
                )
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    //Comprobar la Database y si está vacia cargarla.
    init {
        viewModelScope.launch {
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

    fun guardarRecetaConInfo(receta: Receta, info: InfoNutricional?, pasos: List<String>, onGuardada: (Long) -> Unit) {
        viewModelScope.launch {
            val recetaId = database.withTransaction { //Esto hace que todas las operaciones sean en bloque, si una falla a mitad se deshace lo anterior, devuelve el valor id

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
            onGuardada(recetaId)
        }
    }
    fun getRecetaCompletaById(recetaId: Long): Flow<RecetaCompleta?> = recetaDao.getRecetaCompleta(recetaId)

    fun deleteReceta(recetaId: Long) {
        viewModelScope.launch { recetaDao.deleteById(recetaId) }
    }

    fun asignarRecetaMenu (dia: Long, momento: String, recetaId: Long) {
        viewModelScope.launch {
            menuRecetaDao.asignarReceta(
                MenuReceta(
                    menuId = dia,
                    momento = momento,
                    recetaId = recetaId
                )
            )
        }
    }

    fun quitarRecetaMenu (dia: Long, momento: String) {
        viewModelScope.launch {
            menuRecetaDao.quitarReceta(
                menuId = dia,
                momento = momento
            )
        }
    }


}