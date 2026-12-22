package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.dataClass.RecetaExplorada
import com.example.recetarioapp.ui.components.RecetaExploradaCard
import com.example.recetarioapp.ui.theme.RecetarioAppTheme
import com.example.recetarioapp.viewModel.ExplorarUiState

@Composable
fun ExplorarScreen (
    modifier: Modifier,
    estado: ExplorarUiState,
    onBuscar: (String) -> Unit,
    onRecetaClick: (RecetaExplorada) -> Unit,
    onCrearManualClick: () -> Unit
){
    //El texto del buscador es estado de la pantalla: solo se pasa al ViewModel al buscar
    var busqueda by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    fun buscar() {
        if (busqueda.isNotBlank()) {
            focusManager.clearFocus() //Oculta el teclado
            onBuscar(busqueda.trim())
        }
    }

    Column(
        modifier = modifier
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        //Buscador
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                modifier = Modifier.weight(1f),
                value = busqueda,
                onValueChange = { busqueda = it },
                label = { Text("Buscar receta (en inglés)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { buscar() })
            )
            FilledIconButton(
                onClick = { buscar() },
                enabled = busqueda.isNotBlank()
            ) {
                Icon(
                    painter = painterResource(R.drawable.search_icon),
                    contentDescription = "Buscar"
                )
            }
        }

        //Creación manual
        ElevatedCard (
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ),
            onClick = { onCrearManualClick() }
        ) {
            Text(
                modifier = Modifier
                    .padding(8.dp),
                text = "¿No la encuentras? Créala tú",
                style = MaterialTheme.typography.titleMedium
            )
        }

        //Resultado: el when obliga a tratar todos los estados de la interfaz sellada
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when (estado) {
                ExplorarUiState.Inicial -> MensajeExplorar(
                    texto = "Busca recetas por su nombre en inglés: chicken, pasta, cake..."
                )

                ExplorarUiState.Cargando -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )

                ExplorarUiState.SinResultados -> MensajeExplorar(
                    texto = "No se han encontrado recetas. Prueba con otra palabra."
                )

                is ExplorarUiState.Error -> Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = estado.mensaje,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.error
                    )
                    Button(onClick = { buscar() }) {
                        Text("Reintentar")
                    }
                }

                is ExplorarUiState.Exito -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(estado.recetas) { receta ->
                        RecetaExploradaCard(
                            modifier = Modifier,
                            receta = receta,
                            onClick = { onRecetaClick(receta) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MensajeExplorar(
    texto: String
){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ExplorarScreenPreview(){
    RecetarioAppTheme {
        ExplorarScreen(
            modifier = Modifier,
            estado = ExplorarUiState.Exito(
                listOf(
                    RecetaExplorada(
                        nombre = "Chicken Handi",
                        categoria = "Chicken",
                        pais = "India",
                        imagen = null,
                        youtube = null,
                        pasos = emptyList()
                    ),
                    RecetaExplorada(
                        nombre = "Spanish Chicken",
                        categoria = "Chicken",
                        pais = "Spain",
                        imagen = null,
                        youtube = null,
                        pasos = emptyList()
                    )
                )
            ),
            onBuscar = { },
            onRecetaClick = { },
            onCrearManualClick = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ExplorarScreenErrorPreview(){
    RecetarioAppTheme {
        ExplorarScreen(
            modifier = Modifier,
            estado = ExplorarUiState.Error("Fallo en la búsqueda. Comprueba tu conexión a Internet"),
            onBuscar = { },
            onRecetaClick = { },
            onCrearManualClick = { }
        )
    }
}
