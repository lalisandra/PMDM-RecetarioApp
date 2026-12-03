package com.example.recetarioapp.ui.components.submenus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasosRecetaForm(
    pasosIniciales: List<String>,
    onAceptar: (List<String>) -> Unit,
    onCancelar: () -> Unit
) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    // Copia de trabajo del panel. Es una lista observable: cada add, removeAt o
    // asignación pasos[i] = ... provoca recomposición sin tener que copiar la lista.
    val pasos = remember { mutableStateListOf<String>().apply { addAll(pasosIniciales) } }

    // Cierra el panel con su animación y después avisa al padre
    fun cerrar(accion: () -> Unit) {
        scope.launch { sheetState.hide() }.invokeOnCompletion { accion() }
    }

    ModalBottomSheet(
        onDismissRequest = onCancelar,   // tocar fuera, arrastrar hacia abajo o "Atrás"
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
                .imePadding()                          // que el teclado no tape los campos
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Pasos", style = MaterialTheme.typography.titleLarge)
            Text(
                "Escribe cada paso por separado. Los pasos vacíos no se guardan.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (pasos.isEmpty()) {
                Text(
                    "Todavía no hay pasos",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            pasos.forEachIndexed { index, texto ->
                FilaPaso(
                    numero = index + 1,
                    texto = texto,
                    esPrimero = index == 0,
                    esUltimo = index == pasos.lastIndex,
                    onCambio = { pasos[index] = it },
                    onSubir = { pasos.mover(index, index - 1) },
                    onBajar = { pasos.mover(index, index + 1) },
                    onBorrar = { pasos.removeAt(index) }
                )
            }

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { pasos.add("") }
            ) { Text("+ Añadir paso") }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                TextButton(onClick = { cerrar(onCancelar) }) { Text("Cancelar") }
                Button(
                    onClick = {
                        // Igual que "ficha vacía -> null": los pasos en blanco se descartan
                        val resultado = pasos.map { it.trim() }.filter { it.isNotBlank() }
                        cerrar { onAceptar(resultado) }
                    }
                ) { Text("Aceptar") }
            }
        }
    }
}

@Composable
private fun FilaPaso(
    numero: Int,
    texto: String,
    esPrimero: Boolean,
    esUltimo: Boolean,
    onCambio: (String) -> Unit,
    onSubir: () -> Unit,
    onBajar: () -> Unit,
    onBorrar: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = texto,
            onValueChange = onCambio,
            label = { Text("Paso $numero") },
            maxLines = 4
        )

        // Reordenar: reutilizamos arrow_back girado (90° = arriba, -90° = abajo)
        Column {
            IconButton(onClick = onSubir, enabled = !esPrimero) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back),
                    contentDescription = "Subir paso $numero",
                    modifier = Modifier.rotate(90f)
                )
            }
            IconButton(onClick = onBajar, enabled = !esUltimo) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back),
                    contentDescription = "Bajar paso $numero",
                    modifier = Modifier.rotate(-90f)
                )
            }
        }

        IconButton(onClick = onBorrar) {
            Icon(
                painter = painterResource(R.drawable.delete_icon),
                contentDescription = "Borrar paso $numero"
            )
        }
    }
}

// Mueve un elemento de la posición "desde" a "hasta" (si "hasta" está dentro de la lista)
private fun <T> MutableList<T>.mover(desde: Int, hasta: Int) {
    if (hasta !in indices) return
    val elemento = removeAt(desde)
    add(hasta, elemento)
}