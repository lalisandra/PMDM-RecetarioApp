package com.example.recetarioapp.viewModel

import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.Receta

data class MenuDiaUI (
    val menuDia: MenuDia,

    val comida: Receta?,
    val cena: Receta?
)