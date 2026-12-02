package com.example.recetarioapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.RecetarioDatabase.Companion.getDatabase
import com.example.recetarioapp.model.relations.RecetaConInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecetarioViewModel (application: Application): AndroidViewModel(application) {

    private val recetaDao = getDatabase(application).recetaDao()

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

    //CREAR
    fun crearReceta(receta: RecetaConInfo, onGuardada: (Long) -> Unit) {
        viewModelScope.launch { onGuardada(recetaDao.insert(receta)) }
    }


    //READ
    fun getRecetaId(recetaId: Long): Flow<Receta?> = recetaDao.getById(recetaId)
    fun getRecetaInfoId(recetaId: Long): Flow<RecetaConInfo?> = recetaDao.getRecetaInfo(recetaId)

    //UPDATE
    fun guardarReceta(receta: Receta) {
        viewModelScope.launch { recetaDao.upsert(receta) }
    }

    //DELETE
    fun deleteReceta(recetaId: Long) {
        viewModelScope.launch { recetaDao.deleteById(recetaId) }
    }

}