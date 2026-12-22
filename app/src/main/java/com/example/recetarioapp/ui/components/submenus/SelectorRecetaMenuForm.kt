package com.example.recetarioapp.ui.components.submenus

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.entities.Receta
import kotlinx.coroutines.launch

/**
 * Panel para elegir la receta de un hueco del menú (un día + un momento).
 * - Si el hueco tiene receta, la muestra arriba con la opción de quitarla.
 * - Debajo, la lista de recetas: al tocar una se asigna y el panel se cierra.
 * Se guarda al momento: no hay botón Aceptar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorRecetaMenuForm(
    titulo: String,
    recetaActual: Receta?,
    recetas: List<Receta>,
    onElegir: (recetaId: Long) -> Unit,
    onAnadirReceta: () -> Unit,
    onQuitar: () -> Unit,
    onCerrar: () -> Unit
) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    // Cierra el panel con su animación y después avisa al padre
    fun cerrar(accion: () -> Unit) {
        scope.launch { sheetState.hide() }.invokeOnCompletion { accion() }
    }

    ModalBottomSheet(
        onDismissRequest = onCerrar,   // tocar fuera, arrastrar hacia abajo o "Atrás"
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            // 1. Título: día y momento
            Text(text = titulo, style = MaterialTheme.typography.titleLarge)

            // 2. Receta actual (solo si el hueco está ocupado)
            if (recetaActual != null) {
                OutlinedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.outlinedCardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    )
                ) {
                    ListItem(
                        headlineContent = { Text(recetaActual.nombre) },
                        supportingContent = { Text(resumenReceta(recetaActual)) },
                        trailingContent = {
                            IconButton(onClick = { cerrar(onQuitar) }) {
                                Icon(
                                    painter = painterResource(R.drawable.delete_icon),
                                    contentDescription = "Quitar receta"
                                )
                            }
                        },
                        // Transparente para que se vea el color de la tarjeta
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                    )
                }
            } else {
                Text(
                    text = "Sin receta asignada",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            // 3. Lista de recetas para elegir
            Text(text = "Elige una receta", style = MaterialTheme.typography.titleSmall)

            LazyColumn(
                // weight con fill = false: ocupa lo que necesite, pero nunca más del alto disponible
                modifier = Modifier.weight(1f, fill = false)
            ) {
                items(recetas, key = { it.id }) { receta ->
                    val esActual = receta.id == recetaActual?.id

                    ListItem(
                        modifier = Modifier.clickable {
                            // Si toca la que ya está asignada, solo cerramos
                            if (esActual) cerrar(onCerrar)
                            else cerrar { onElegir(receta.id) }
                        },
                        headlineContent = { Text(receta.nombre) },
                        supportingContent = { Text(resumenReceta(receta)) },
                        trailingContent = if (esActual) {
                            {
                                Text(
                                    text = "Actual",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        } else null,
                        colors = ListItemDefaults.colors(
                            containerColor = if (esActual) MaterialTheme.colorScheme.secondaryContainer
                            else Color.Transparent
                        )
                    )
                }
                item {
                    ListItem(
                        modifier = Modifier.clickable { cerrar { onAnadirReceta()} },
                        headlineContent = {
                            Text(
                                text = "Añadir receta",
                                color = MaterialTheme.colorScheme.primary
                            ) },
                        leadingContent = {
                            Icon(
                                painter = painterResource(R.drawable.edit_icon),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        colors = ListItemDefaults.colors( containerColor = Color.Transparent )
                    )
                }
            }
        }
    }
}

// "25 min · Media"
private fun resumenReceta(receta: Receta): String =
    "${receta.tiempo} min · ${receta.dificultad}"