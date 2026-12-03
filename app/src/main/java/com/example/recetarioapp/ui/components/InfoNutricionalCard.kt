package com.example.recetarioapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.ui.components.submenus.aTexto
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

@Composable
fun InfoRecetaCard(
    modifier: Modifier,
    info: InfoNutricional?
){
    if (info == null) {
        Card(
            modifier = modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ),
        ) {
            Text(
                modifier = Modifier
                    .padding(8.dp),
                text = "Sin información nutricional"
            )
        }
    }
    else{
        Card(
            modifier = modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ),
        ) {
            Column(
                modifier = Modifier
                    .padding(12.dp)
            ){
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        modifier = Modifier
                            .height(32.dp)
                            .aspectRatio(1f),
                        painter = painterResource(R.drawable.fire),
                        contentDescription = "Icono calorias"

                    )
                    Text(
                        modifier = Modifier,
                        text = "${info.calorias.aTexto()} Kcal",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MacroChip(
                        modifier = Modifier.weight(1f),
                        imagen = R.drawable.proteina,
                        macro = "Proteinas",
                        cant = info.proteinas
                    )
                    MacroChip(
                        modifier = Modifier.weight(1f),
                        imagen = R.drawable.hidratos,
                        macro = "Hidratos",
                        cant = info.hidratos
                    )
                    MacroChip(
                        modifier = Modifier.weight(1f),
                        imagen = R.drawable.grasas,
                        macro = "Grasas",
                        cant = info.grasas
                    )
                }
            }

        }
    }
}

@Composable
fun MacroChip (
    modifier: Modifier,
    imagen: Int,
    macro: String,
    cant: Double?
){
    Row(
        modifier = modifier

    ) {
        Image(
            modifier = Modifier
                .height(24.dp)
                .aspectRatio(1f),
            painter = painterResource(imagen),
            contentDescription = macro
        )
        Spacer(
            modifier = Modifier
                .width(8.dp)
        )
        Column(

        ) {
            val texto = cant?.let { "${it.aTexto()} g" } ?: "—"
            Text(
                text = texto,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = macro,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InfoRecetaCardPreview() {
    RecetarioAppTheme{
        InfoRecetaCard(
            modifier = Modifier,
            info = InfoNutricional(
                recetaId = 0,
                calorias = 367.0,
                grasas = 46.0,
                hidratos = 150.0,
                proteinas = 98.0
            )
        )
    }
}