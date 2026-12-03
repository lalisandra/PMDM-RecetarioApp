package com.example.recetarioapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

@Composable
fun PasosRecetaCard(
    modifier: Modifier,
    pasos: List<String>
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    modifier = Modifier
                        .height(32.dp)
                        .aspectRatio(1f),
                    painter = painterResource(R.drawable.lists_icon),
                    contentDescription = "Icono pasos"
                )
                Text(
                    text = "Preparación",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                )

            if (pasos.isEmpty()) {
                Text(
                    text = "Sin pasos",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                pasos.forEachIndexed { index, texto ->
                    PasoItem(numero = index + 1, texto = texto)
                }
            }
        }
    }
}

@Composable
private fun PasoItem(
    numero: Int,
    texto: String
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Número del paso dentro de un círculo
        Surface(
            modifier = Modifier.size(28.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "$numero",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }

        Text(
            modifier = Modifier
                .weight(1f)
                .padding(top = 4.dp),
            text = texto,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PasosRecetaCardPreview() {
    RecetarioAppTheme{
        PasosRecetaCard(
            modifier = Modifier,
            pasos = listOf(
                "Cocer la pasta en abundante agua con sal.",
                "Dorar la panceta en una sartén sin aceite.",
                "Batir los huevos con el parmesano y la pimienta.",
                "Mezclar todo fuera del fuego para que la salsa quede cremosa."
            )
        )
    }
}