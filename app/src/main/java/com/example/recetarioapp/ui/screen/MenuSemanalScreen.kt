package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.Momento
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.ui.components.MenuDiaCard
import com.example.recetarioapp.ui.components.submenus.SelectorRecetaMenuForm
import com.example.recetarioapp.ui.theme.RecetarioAppTheme
import com.example.recetarioapp.viewModel.MenuDiaUI

// Hueco del menú que se está editando: un día + un momento
private data class HuecoMenu(
    val nDia: Long,
    val momento: String
)

@Composable
fun MenuSemanalScreen (
    modifier: Modifier,
    listaRecetas: List<Receta>,
    menuSemanal: List<MenuDiaUI>,
    onAsignar: (dia: Long, momento: String, recetaId: Long) -> Unit,
    onQuitar: (dia: Long, momento: String) -> Unit,
    onAnadirReceta: (dia: Long, momento: String) -> Unit,
){
    // Un solo estado: null = selector cerrado; con valor = selector abierto para ese hueco
    var huecoSeleccionado by remember { mutableStateOf<HuecoMenu?>(null) }

    Column(modifier = modifier) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer
        ){
            Row (
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Image(
                    modifier = Modifier
                        .size(32.dp),
                    painter = painterResource(R.drawable.planificador),
                    contentDescription = "Semana",
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer)
                )
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Semana 51 (7 - 13 diciembre)",
                    style = MaterialTheme.typography.titleLarge
                )
                Image(
                    modifier = Modifier
                        .size(24.dp),
                    painter = painterResource(R.drawable.arrow_drop_down),
                    contentDescription = "Semana",
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer)
                )

            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(menuSemanal, key = { it.menuDia.nDia }) { menuDiaUI ->
                MenuDiaCard(
                    menuDiaUI = menuDiaUI,
                    onMomentoClick = { momento ->
                        huecoSeleccionado = HuecoMenu(menuDiaUI.menuDia.nDia, momento)
                    }
                )
            }
        }
    }

    // Selector de receta para el hueco seleccionado
    huecoSeleccionado?.let { hueco ->
        // La receta actual no se guarda en otro estado: se busca en el menú,
        // así se actualiza sola si cambia mientras el panel está abierto
        val menuDiaUI = menuSemanal.find { it.menuDia.nDia == hueco.nDia }
        val recetaActual = when (hueco.momento) {
            Momento.COMIDA -> menuDiaUI?.comida
            else -> menuDiaUI?.cena
        }
        val nombreDia = menuDiaUI?.menuDia?.dia ?: ""
        val nombreMomento = hueco.momento.replaceFirstChar { it.uppercase() }

        SelectorRecetaMenuForm(
            titulo = "$nombreDia · $nombreMomento",
            recetaActual = recetaActual,
            recetas = listaRecetas,
            onElegir = { recetaId ->
                onAsignar(hueco.nDia, hueco.momento, recetaId)
                huecoSeleccionado = null
            },
            onQuitar = {
                onQuitar(hueco.nDia, hueco.momento)
                huecoSeleccionado = null
            },
            onCerrar = { huecoSeleccionado = null },
            onAnadirReceta = {
                huecoSeleccionado = null
                onAnadirReceta(hueco.nDia, hueco.momento) }
        )
    }

}

@Preview(showBackground = true)
@Composable
fun MenuSemanalScreenPreview(){
    RecetarioAppTheme {
        MenuSemanalScreen(
            modifier = Modifier,
            listaRecetas = listOf(
                Receta(
                    id = 1,
                    nombre = "Receta I",
                    tiempo = 5,
                    dificultad = Dificultad.FACIL,
                    descripcion = " "
                ),
                Receta(
                    id = 2,
                    nombre = "Receta II",
                    tiempo = 15,
                    dificultad = Dificultad.MEDIA,
                    descripcion = " "
                ),
                Receta(
                    id = 3,
                    nombre = "Receta III",
                    tiempo = 25,
                    dificultad = Dificultad.DIFICIL,
                    descripcion = " "
                )
            ),
            menuSemanal = listOf(
                MenuDiaUI(
                    menuDia = MenuDia(1),
                    comida = null,
                    cena = Receta(
                        id = 3,
                        nombre = "Receta III",
                        tiempo = 25,
                        dificultad = Dificultad.DIFICIL,
                        descripcion = " "
                    )
                ),
                MenuDiaUI(
                    menuDia = MenuDia(2),
                    comida = Receta(
                        id = 1,
                        nombre = "Receta I",
                        tiempo = 5,
                        dificultad = Dificultad.FACIL,
                        descripcion = " "
                    ),
                    cena = Receta(
                        id = 2,
                        nombre = "Receta II",
                        tiempo = 15,
                        dificultad = Dificultad.MEDIA,
                        descripcion = " "
                    )
                ),
            ),
            onAsignar = { _,_,_ -> },
            onQuitar = { _,_ -> },
            onAnadirReceta = { _, _ -> }
        )
    }
}