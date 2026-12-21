package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.ui.theme.RecetarioAppTheme
import com.example.recetarioapp.R
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.viewModel.MenuDiaUI
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun HomeScreen (
    modifier: Modifier,
    recetas: List<Receta>,
    menuHoy: MenuDiaUI,
    onFavRecetaClick: (Long) -> Unit
) {
    val scrollState = rememberScrollState()

    Surface() {
        Column(
            modifier = modifier
                .padding(12.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(8.dp),

        ) {

            WidgetHeader(
                icono = R.drawable.favorite_icon,
                texto = "Mis recetas favoritas"
            )
            FavScroll(
                modifier = Modifier.fillMaxWidth(),
                recetas = recetas,
                onRecetaClick = { onFavRecetaClick(it) }
            )

            Spacer(Modifier.height(8.dp))

            WidgetHeader(
                icono = R.drawable.planificador,
                texto = "El menú de hoy"
            )
            MenuHoy(
                dia = menuHoy.menuDia.dia,
                comida = menuHoy.comida,
                cena = menuHoy.cena,
                onRecetaClick = { onFavRecetaClick(it) }
            )

        }
    }
}

@Composable
fun WidgetHeader (
    icono: Int,
    texto: String,
) {
    Row (
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier.size(24.dp),
            painter = painterResource(icono),
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary),
            contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(
            text = texto,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary)
    }
    HorizontalDivider()
}

@Composable
fun MenuHoy(
    dia: String,
    comida: Receta?,
    cena: Receta?,
    onRecetaClick: (Long) -> Unit
) {

    val fecha = remember {
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Calendar.getInstance().time)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = dia,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = fecha,
                style = MaterialTheme.typography.titleSmall
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(
                    modifier = Modifier.weight(0.5f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Comida",
                        style = MaterialTheme.typography.titleMedium
                    )

                    if (comida != null) {
                        RecetaHomeCard(
                            modifier = Modifier.fillMaxWidth(),
                            receta = comida,
                            onClick = { onRecetaClick(comida.id)}
                        )
                    } else {
                        Card (
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer
                            )
                        ) {
                            Text(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .align(Alignment.CenterHorizontally),
                                text = "Sin planificar",
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(0.5f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Cena",
                        style = MaterialTheme.typography.titleMedium
                    )

                    if (cena != null) {
                        RecetaHomeCard(
                            modifier = Modifier.fillMaxWidth(),
                            receta = cena,
                            onClick = { onRecetaClick(cena.id)}
                        )
                    } else {
                        Card (
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer
                            )
                        ) {
                            Text(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .align(Alignment.CenterHorizontally),
                                text = "Sin planificar",
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }
                }

            }
        }
    }
}



@Composable
fun FavScroll (
    modifier: Modifier,
    recetas: List<Receta>,
    onRecetaClick: (Long) -> Unit
) {
    LazyRow(
        modifier = modifier.padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(recetas) { receta ->
            RecetaHomeCard(
                modifier = Modifier,
                receta = receta,
                onClick = { onRecetaClick(receta.id) }
            )
        }
    }
}

@Composable
fun RecetaHomeCard(
    modifier: Modifier,
    receta: Receta,
    onClick: (Long) -> Unit
){
    Card (
        modifier = modifier
            .width(140.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        ),
        onClick = { onClick(receta.id)}
    ) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                modifier = Modifier.size(120.dp),
                painter = painterResource(R.drawable.image_mockup),
                contentDescription = "Receta"
            )

            Spacer(Modifier.height(4.dp))

            Text(
                modifier = Modifier.height(48.dp),
                text = receta.nombre,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview (showBackground = true)
@Composable
fun HomeScreenPreview (){
    val recetas = listOf(
        Receta( id = 0, nombre = "Receta I", tiempo = 5, dificultad = Dificultad.FACIL, descripcion = " " ),
        Receta( id = 0, nombre = "Receta II", tiempo = 15, dificultad = Dificultad.MEDIA, descripcion = " " ),
        Receta( id = 0, nombre = "Receta III", tiempo = 25, dificultad = Dificultad.DIFICIL, descripcion = " " )
    )

    RecetarioAppTheme {
        HomeScreen(
            modifier = Modifier,
            recetas = recetas,
            menuHoy = MenuDiaUI(
                menuDia = MenuDia(1),
                comida = Receta( id = 0, nombre = "Receta I", tiempo = 5, dificultad = Dificultad.FACIL, descripcion = " " ),
                cena = null
                //cena = Receta( id = 0, nombre = "Receta I", tiempo = 5, dificultad = Dificultad.FACIL, descripcion = " " )
            ),
            onFavRecetaClick = { }
        )
    }
}