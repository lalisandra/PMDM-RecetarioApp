package com.example.recetarioapp.model.dataClass

data class RecetaExplorada (

    val nombre: String,

    val categoria: String?,
    val pais: String?,
    val imagen: String?,
    val youtube: String?,

    val pasos: List<String>
)