package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.ui.components.submenus.InfoNutricionalForm
import com.example.recetarioapp.ui.components.submenus.PasosRecetaForm
import com.example.recetarioapp.ui.theme.RecetarioAppTheme
import com.example.recetarioapp.validacion.RecetaFormValidator

@Composable
fun RecetaFormScreen(
    modifier: Modifier,
    recetaInicial: Receta?,
    infoInicial: InfoNutricional?,
    pasosIniciales: List<String>,
    onSaveClick: (Receta, InfoNutricional?, List<String>) -> Unit,
    onCancelarClick: () -> Unit
){
    val dificultadOptions = listOf(
        Dificultad.FACIL,
        Dificultad.MEDIA,
        Dificultad.DIFICIL
    )

    //Si la receta no es nula (estamos editando o guardando una de la API) cargamos las variables con sus datos
    //si lo es (nueva receta) los inicializamos "vacios"
    //Lo que la API no trae (tiempo 0, dificultad "") se muestra vacío y se valida: no se inventa
    var nombre by remember {
        mutableStateOf(recetaInicial?.nombre ?: "")
    }

    var tiempo by remember {
        mutableStateOf(recetaInicial?.tiempo?.takeIf { it > 0 }?.toString() ?: "")
    }

    var dificultadIndex by remember {
        mutableIntStateOf(dificultadOptions.indexOf(recetaInicial?.dificultad)) // -1 = sin seleccionar
    }

    var descripcion by remember  {
        mutableStateOf(recetaInicial?.descripcion ?: "")
    }

    var infoNutricional by remember { mutableStateOf(infoInicial) }
    var pasosReceta by remember { mutableStateOf(pasosIniciales) }

    //Formulario InfoNutricional
    var mostrarEditorInfo by remember { mutableStateOf(false) }
    var mostrarEditorPasos by remember { mutableStateOf(false) }

    //Variables de validación
    var errorNombre by remember { mutableStateOf<String?>(null) }
    var errorTiempo by remember { mutableStateOf<String?>(null) }
    var errorDificultad by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = nombre,
            onValueChange = {nombre = it},
            label = { Text("Nombre") },
            isError = errorNombre != null,
            supportingText = { errorNombre?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
        )

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = tiempo,
            onValueChange = {tiempo = it },
            label = { Text("Tiempo (min)") },
            isError = errorTiempo != null,
            supportingText = { errorTiempo?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }}
        )

        Text(
            text = "Dificultad",
            style = MaterialTheme.typography.labelSmall
        )

        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            dificultadOptions.forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = dificultadOptions.size
                    ),
                    onClick = {
                        dificultadIndex = index
                        errorDificultad = null
                    },
                    selected = index == dificultadIndex,
                    label = { Text(label) }
                )
            }
        }

        errorDificultad?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            value = descripcion,
            onValueChange = {descripcion = it},
            label = { Text("Descripción") }

        )

        SeccionFormItem(
            icono = R.drawable.fire,
            titulo = "Información nutricional",
            onClick = { mostrarEditorInfo = true },
        ) {
            val info = infoNutricional // Esto es para evadir el SmartCast de infoNutricional (no asegura que no es null despues del if)

            if (info == null) {
                Text(
                    text = "Sin información nutricional",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            else {
                Column {
                    Text(
                        text = info.calorias?.let { "$it kcal" } ?: "-",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "${info.proteinas?.let { "${it}g" } ?: "-"} P · " +
                                "${info.hidratos?.let { "${it}g" } ?: "-"} H · " +
                                "${info.grasas?.let { "${it}g" } ?: "-"} G",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        SeccionFormItem(
            icono = R.drawable.lists_icon,
            titulo = "Pasos",
            onClick = { mostrarEditorPasos = true }
        ) {
            val resumen = when (pasosReceta.size) {
                0 -> "Sin pasos"
                1 -> "1 paso"
                else -> "${pasosReceta.size} pasos"
            }
            Text(text = resumen, style = MaterialTheme.typography.bodyMedium)
        }

        if (mostrarEditorInfo) {
            InfoNutricionalForm(
                infoInicial = infoNutricional,
                recetaId = recetaInicial?.id ?: 0L,
                onAceptar = {
                    infoNutricional = it
                    mostrarEditorInfo = false
                },
                onCancelar = { mostrarEditorInfo = false}
            )
        }

        if (mostrarEditorPasos) {
            PasosRecetaForm(
                pasosIniciales = pasosReceta,
                onAceptar = {
                    pasosReceta = it
                    mostrarEditorPasos = false
                },
                onCancelar = { mostrarEditorPasos = false}
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
        ) {

            TextButton (
                onClick = {
                    onCancelarClick()
                }
            ) {
                Text("Cancelar")
            }

            Button(
                onClick = {

                    errorNombre = RecetaFormValidator.validarNombre(nombre)
                    errorTiempo = RecetaFormValidator.validarTiempo(tiempo)
                    errorDificultad = RecetaFormValidator.validarDificultad(dificultadIndex)
                    //Faltan el resto de Validaciones

                    if (errorNombre == null && errorTiempo == null && errorDificultad == null) {
                        onSaveClick(
                            Receta(
                                id = recetaInicial?.id ?: 0,
                                nombre = nombre,
                                tiempo = tiempo.toInt(),
                                dificultad = dificultadOptions[dificultadIndex],
                                descripcion = descripcion
                            ),
                            infoNutricional,
                            pasosReceta
                        )
                    }
                }
            ) {
                Text("Guardar")
            }
        }


    }
}

@Composable
fun SeccionFormItem(
    modifier: Modifier = Modifier,
    icono: Int,
    titulo: String,
    onClick: () -> Unit,
    contenido: @Composable () -> Unit
) {
    OutlinedCard(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ListItem(
                modifier = Modifier.weight(1f),
                colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                leadingContent = {
                    Image(
                        modifier = Modifier.size(56.dp),
                        painter = painterResource(icono),
                        contentDescription = null
                    )
                },
                headlineContent = {
                    Text(
                        text = titulo,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                },
                supportingContent = contenido
            )
            Image(
                modifier = Modifier
                    .padding(end = 16.dp)
                    .size(24.dp),
                painter = painterResource(R.drawable.arrow_forward),
                contentDescription = "Editar $titulo"
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RecetaFormScreenPreview(){
    RecetarioAppTheme{
        RecetaFormScreen(
            modifier = Modifier.fillMaxSize(),
            onSaveClick = { _, _, _ -> },
            onCancelarClick = { },
            recetaInicial = null,
            infoInicial = InfoNutricional(
                recetaId = 0,
                calorias = 367.0,
                grasas = 46.0,
                hidratos = 150.0,
                proteinas = 98.0
            ),
            pasosIniciales = listOf(
                "Paso 1",
                "Paso 2",
                "Paso 3",
                "Paso 4"
            )
        )
    }
}