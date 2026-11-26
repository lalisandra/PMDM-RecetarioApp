package com.example.recetarioapp.viewModel

import androidx.lifecycle.ViewModel
import com.example.recetarioapp.model.Dificultad
import com.example.recetarioapp.model.Receta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RecetarioViewModel: ViewModel (

){
    private val _listaRecetas = MutableStateFlow(
        listOf(
            Receta(
                id = 1,
                nombre = "Pasta Carbonara",
                tiempo = 25,
                dificultad = Dificultad.MEDIA,
                descripcion = "La clásica receta italiana elaborada con huevo, queso parmesano, panceta y pimienta negra. Cremosa y llena de sabor."
            ),

            Receta(
                id = 2,
                nombre = "Ensalada César",
                tiempo = 15,
                dificultad = Dificultad.FACIL,
                descripcion = "Lechuga romana, pollo a la plancha, picatostes y queso parmesano acompañados de la tradicional salsa César."
            ),

            Receta(
                id = 3,
                nombre = "Lasaña de Carne",
                tiempo = 90,
                dificultad = Dificultad.DIFICIL,
                descripcion = "Capas de pasta fresca rellenas de carne picada, salsa de tomate y bechamel, gratinadas con abundante queso."
            ),

            Receta(
                id = 4,
                nombre = "Tortilla de Patatas",
                tiempo = 40,
                dificultad = Dificultad.MEDIA,
                descripcion = "Uno de los platos más representativos de la cocina española, preparado con patatas, huevos y cebolla opcional."
            ),

            Receta(
                id = 5,
                nombre = "Salmón al Horno con Verduras",
                tiempo = 35,
                dificultad = Dificultad.FACIL,
                descripcion = "Lomo de salmón horneado acompañado de calabacín, zanahoria y cebolla, aliñado con aceite de oliva y hierbas aromáticas."
            )
        )
    )

    val listaRecetas: StateFlow<List<Receta>> = _listaRecetas;

    //CREATE
    fun addReceta(receta: Receta): Boolean {
        val indice = _listaRecetas.value.indexOfFirst { it.id == receta.id }

        if (indice == -1) {
            _listaRecetas.value = _listaRecetas.value + receta
            return true
        }
        return false
    }

    //READ
    fun getAllRecetas(): Flow<List<Receta>> {
        return _listaRecetas
    }

    fun getRecetaId(recetaId: Long): Receta? {
        return _listaRecetas.value.find { it.id == recetaId }
    }

    //UPDATE
    fun updateReceta(receta: Receta): Boolean {
        val indice = _listaRecetas.value.indexOfFirst { it.id == receta.id }

        if (indice != -1) {
            _listaRecetas.value = _listaRecetas.value.map { if (it.id == receta.id) receta else it }
            return true
        }
        return false
    }

    //DELETE
    fun deleteReceta(receta: Receta): Boolean {
        val indice = _listaRecetas.value.indexOfFirst { it.id == receta.id }

        if (indice != -1) {
            _listaRecetas.value = _listaRecetas.value.filter { it.id != receta.id }
            return true
        }
        return false
    }


}