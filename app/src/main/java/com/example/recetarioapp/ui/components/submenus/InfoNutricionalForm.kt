package com.example.recetarioapp.ui.components.submenus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.validacion.RecetaFormValidator
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoNutricionalForm(
    infoInicial: InfoNutricional?,
    recetaId: Long,
    onAceptar: (InfoNutricional?) -> Unit,
    onCancelar: () -> Unit
) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    var calorias by remember { mutableStateOf(infoInicial?.calorias.aTexto()) }
    var proteinas by remember { mutableStateOf(infoInicial?.proteinas.aTexto()) }
    var hidratos by remember { mutableStateOf(infoInicial?.hidratos.aTexto()) }
    var grasas by remember { mutableStateOf(infoInicial?.grasas.aTexto()) }

    var errores by remember { mutableStateOf(List<String?>(4) { null }) }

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
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Información nutricional", style = MaterialTheme.typography.titleLarge)
            Text(
                "Valores por ración. Deja vacío lo que no sepas.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            CampoMacro(
                "Calorías (kcal)",
                calorias,
                errores[0],
                Modifier.fillMaxWidth()
            ) { calorias = it }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CampoMacro(
                    "Proteínas (g)",
                    proteinas,
                    errores[1],
                    Modifier.weight(1f)
                ) { proteinas = it }
                CampoMacro("Hidratos (g)", hidratos, errores[2], Modifier.weight(1f)) {
                    hidratos = it
                }
            }
            CampoMacro("Grasas (g)", grasas, errores[3], Modifier.fillMaxWidth()) { grasas = it }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                TextButton(onClick = { cerrar(onCancelar) }) { Text("Cancelar") }
                Button(
                    onClick = {
                        val textos = listOf(calorias, proteinas, hidratos, grasas)
                        errores = textos.map { RecetaFormValidator.validarMacro(it) }

                        if (errores.all { it == null }) {
                            // Si está todo vacío, no hay ficha
                            val resultado = if (textos.all { it.isBlank() }) null
                            else InfoNutricional(
                                recetaId = recetaId,
                                calorias = RecetaFormValidator.textoADouble(calorias),
                                proteinas = RecetaFormValidator.textoADouble(proteinas),
                                hidratos = RecetaFormValidator.textoADouble(hidratos),
                                grasas = RecetaFormValidator.textoADouble(grasas)
                            )
                            cerrar { onAceptar(resultado) }
                        }
                    }
                ) { Text("Aceptar") }
            }
        }
    }
}

@Composable
private fun CampoMacro(
    etiqueta: String,
    valor: String,
    error: String?,
    modifier: Modifier,
    onCambio: (String) -> Unit
) {
    OutlinedTextField(
        modifier = modifier,
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

internal fun Double?.aTexto(): String = when {
    this == null -> ""
    this % 1.0 == 0.0 -> this.toLong().toString()
    else -> this.toString()
}