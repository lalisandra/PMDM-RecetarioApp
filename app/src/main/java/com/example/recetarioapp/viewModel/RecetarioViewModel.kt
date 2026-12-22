package com.example.recetarioapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.RecetarioDatabase.Companion.getDatabase
import com.example.recetarioapp.model.RecetarioRepository
import com.example.recetarioapp.model.dataClass.RecetaExplorada
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.Momento
import com.example.recetarioapp.model.relations.RecetaCompleta
import com.example.recetarioapp.model.remote.MealApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Hueco del menú desde el que se ha ido a añadir una receta
private data class HuecoPendiente(
    val dia: Long,
    val momento: String
)

class RecetarioViewModel (application: Application): AndroidViewModel(application) {

    private val database = getDatabase(application)
    private val repository = RecetarioRepository(
        database = database,
        mealApi = MealApi.service
    )

    private val _explorarState = MutableStateFlow<ExplorarUiState>(value = ExplorarUiState.Inicial)
    val explorarState = _explorarState.asStateFlow()

    //Receta de la API elegida en Explorar: la usan su detalle y, después, el formulario
    private val _recetaExploradaSeleccionada = MutableStateFlow<RecetaExplorada?>(null)
    val recetaExploradaSeleccionada = _recetaExploradaSeleccionada.asStateFlow()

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
    }

    fun explorarRecetas(busqueda: String) {

        _explorarState.value = ExplorarUiState.Cargando

        viewModelScope.launch {
            try {
                val respuesta = repository.explorarRecetas(busqueda = busqueda)

                if (respuesta.isNotEmpty()) { _explorarState.value = ExplorarUiState.Exito(respuesta) }
                else { _explorarState.value = ExplorarUiState.SinResultados }

            } catch (e: Exception) {
                _explorarState.value = ExplorarUiState.Error("Fallo en la búsqueda. Comprueba tu conexión a Internet")
            }
        }
    }

    fun seleccionarRecetaExplorada(receta: RecetaExplorada) {
        _recetaExploradaSeleccionada.value = receta
    }

    //Si se va a añadir una receta desde el selector del menú, se recuerda el hueco para asignársela al guardarla.
    //No es estado de pantalla (nadie lo observa), por eso basta una variable privada
    private var huecoPendiente: HuecoPendiente? = null

    fun prepararHuecoPendiente(dia: Long, momento: String) {
        huecoPendiente = HuecoPendiente(dia, momento)
    }

    fun limpiarHuecoPendiente() {
        huecoPendiente = null
    }

    //Guarda una receta nueva (a mano o desde la API). Si se llegó desde el selector del menú,
    //la asigna a ese hueco y lo indica en desdeMenu para que la navegación vuelva al menú
    fun guardarRecetaNueva(receta: Receta, info: InfoNutricional?, pasos: List<String>, onGuardada: (recetaId: Long, desdeMenu: Boolean) -> Unit) {
        viewModelScope.launch {
            val nuevaRecetaId = repository.guardarRecetaCompleta(receta, info, pasos)

            val hueco = huecoPendiente
            if (hueco != null) {
                repository.asignarRecetaMenu(hueco.dia, hueco.momento, nuevaRecetaId)
                huecoPendiente = null
            }

            onGuardada(nuevaRecetaId, hueco != null)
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