package com.example.recetarioapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.RecetarioDatabase.Companion.getDatabase
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.relations.RecetaCompleta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecetarioViewModel (application: Application): AndroidViewModel(application) {

    private val database = getDatabase(application)
    private val recetaDao = database.recetaDao()
    private val infoDao = database.infoNutricionalDao()
    private val pasosDao = database.pasoRecetaDao()

    val listaRecetas = recetaDao.getAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    //Comprobar la Database y si está vacia cargarla.
    init {
        viewModelScope.launch {
            if (recetaDao.contarRecetas() == 0)
                recetaDao.cargarDatabase(
                    listOf(
                        Receta(
                            id = 0,
                            nombre = "Pasta Carbonara",
                            tiempo = 25,
                            dificultad = Dificultad.MEDIA,
                            descripcion = "La clásica receta italiana elaborada con huevo, queso parmesano, panceta y pimienta negra. Cremosa y llena de sabor."
                        ),

                        Receta(
                            id = 0,
                            nombre = "Ensalada César",
                            tiempo = 15,
                            dificultad = Dificultad.FACIL,
                            descripcion = "Lechuga romana, pollo a la plancha, picatostes y queso parmesano acompañados de la tradicional salsa César."
                        ),

                        Receta(
                            id = 0,
                            nombre = "Lasaña de Carne",
                            tiempo = 90,
                            dificultad = Dificultad.DIFICIL,
                            descripcion = "Capas de pasta fresca rellenas de carne picada, salsa de tomate y bechamel, gratinadas con abundante queso."
                        ),

                        Receta(
                            id = 0,
                            nombre = "Tortilla de Patatas",
                            tiempo = 40,
                            dificultad = Dificultad.MEDIA,
                            descripcion = "Uno de los platos más representativos de la cocina española, preparado con patatas, huevos y cebolla opcional."
                        ),

                        Receta(
                            id = 0,
                            nombre = "Salmón al Horno con Verduras",
                            tiempo = 35,
                            dificultad = Dificultad.FACIL,
                            descripcion = "Lomo de salmón horneado acompañado de calabacín, zanahoria y cebolla, aliñado con aceite de oliva y hierbas aromáticas."
                        )
                    )
                )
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

    fun getRecetaId(recetaId: Long): Flow<Receta?> = recetaDao.getById(recetaId)
    fun getRecetaConInfoById(recetaId: Long): Flow<RecetaCompleta?> = recetaDao.getRecetaInfo(recetaId)

    fun deleteReceta(recetaId: Long) {
        viewModelScope.launch { recetaDao.deleteById(recetaId) }
    }


}