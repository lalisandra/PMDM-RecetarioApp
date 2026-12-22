package com.example.recetarioapp.model.dataClass

import com.example.recetarioapp.model.entities.Receta

data class RecetaExplorada (

    val nombre: String,

    val categoria: String?,
    val pais: String?,
    val imagen: String?,
    val youtube: String?,

    val pasos: List<String>
)

//Convierte la receta explorada en una receta nueva (id 0) para abrir el formulario.
//La API no trae tiempo, dificultad ni descripción: 0 y "" significan "sin valor"
//y el formulario los muestra vacíos para que el usuario los complete.
fun RecetaExplorada.toRecetaNueva(): Receta = Receta(
    id = 0,
    nombre = nombre,
    tiempo = 0,
    dificultad = "",
    descripcion = ""
)