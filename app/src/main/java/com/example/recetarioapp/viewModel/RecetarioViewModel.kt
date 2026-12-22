package com.example.recetarioapp.viewModel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.RecetarioDatabase.Companion.getDatabase
import com.example.recetarioapp.model.RecetarioRepository
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.Momento
import com.example.recetarioapp.model.relations.RecetaCompleta
import com.example.recetarioapp.model.remote.MealApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class RecetarioViewModel (application: Application): AndroidViewModel(application) {

    private val database = getDatabase(application)

    private val repository = RecetarioRepository(
        database = database,
        mealApi = MealApi.service
    )

    val listaRecetas = repository.getAllRecetas().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val menuSemanal = combine(
        repository.getAllMenuDia(),
        repository.getMenuSemanal()) { dias, huecos ->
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
        viewModelScope.launch { repository.precargaSiBDVacia() }
        viewModelScope.launch {
            try {
                var r = repository.explorarRecetas("chicken")
                Log.d("API", "Tamaño de la respuesta: ${r.size.toString()}")
                Log.d("API", "Primera receta: ${r[0].nombre}")
                Log.d("API", "#Pasos: ${r[0].pasos.size.toString()}")
                Log.d("API", "Paso 1: ${r[0].pasos[0]}")

                r = repository.explorarRecetas("sticky")
                Log.d("API", "Tamaño de la respuesta: ${r.size.toString()}")
                Log.d("API", "Primera receta: ${r[0].nombre}")
                Log.d("API", "#Pasos: ${r[0].pasos.size.toString()}")
                Log.d("API", "Paso 1: ${r[0].pasos[0]}")
            } catch (e: Exception) {
                Log.d("API", e.message.toString())
            }
        }
    }

    fun guardarRecetaCompleta(receta: Receta, info: InfoNutricional?, pasos: List<String>, onGuardada: (Long) -> Unit) {
        viewModelScope.launch {
            val nuevaRecetaId = repository.guardarRecetaCompleta(receta, info, pasos)
            onGuardada(nuevaRecetaId)
        }
    }

    fun getRecetaCompletaById(recetaId: Long) : Flow<RecetaCompleta?> = repository.getRecetaCompletaById(recetaId)

    fun deleteReceta(recetaId: Long) {
        viewModelScope.launch { repository.deleteRecetaById(recetaId) }
    }

    fun asignarRecetaMenu (dia: Long, momento: String, recetaId: Long) {
        viewModelScope.launch { repository.asignarRecetaMenu(dia, momento, recetaId) }
    }

    fun quitarRecetaMenu (dia: Long, momento: String) {
        viewModelScope.launch { repository.quitarRecetaMenu(dia, momento)}
    }


}