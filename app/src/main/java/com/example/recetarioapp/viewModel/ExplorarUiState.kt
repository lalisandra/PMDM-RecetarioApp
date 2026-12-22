package com.example.recetarioapp.viewModel

import com.example.recetarioapp.model.dataClass.RecetaExplorada

sealed interface ExplorarUiState {

    data object Inicial: ExplorarUiState
    data object Cargando: ExplorarUiState
    data object SinResultados: ExplorarUiState

    data class Exito(val recetas: List<RecetaExplorada>): ExplorarUiState
    data class Error(val mensaje: String): ExplorarUiState

}