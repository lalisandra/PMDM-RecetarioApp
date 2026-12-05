package com.example.recetarioapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.recetarioapp.ui.theme.RecetarioAppTheme
import com.example.recetarioapp.viewModel.MenuDiaUI

@Composable
fun MenuDiaCard (
    menuDiaUI: MenuDiaUI,
    onMomentoClick: (momento: String) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = menuDiaUI.menuDia.dia,
                style = MaterialTheme.typography.headlineSmall
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    modifier = Modifier.size(32.dp),
                    painter = painterResource(R.drawable.comida),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSecondaryContainer),
                    contentDescription = "Comida"
                )

                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = CardDefaults.outlinedCardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    onClick = { onMomentoClick(Momento.COMIDA) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.weight(1f),
                            text = menuDiaUI.comida?.nombre ?: "---",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Image(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(R.drawable.arrow_right),
                            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onTertiaryContainer),
                            contentDescription = "Cambiar comida"
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    modifier = Modifier.size(32.dp),
                    painter = painterResource(R.drawable.cena),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSecondaryContainer),
                    contentDescription = "Cena"
                )

                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = CardDefaults.outlinedCardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    onClick = { onMomentoClick(Momento.CENA) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.weight(1f),
                            text = menuDiaUI.cena?.nombre ?: "---",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Image(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(R.drawable.arrow_right),
                            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onTertiaryContainer),
                            contentDescription = "Cambiar cena"
                        )

                    }
                }
            }
        }
    }

}

@Preview( showBackground = false)
@Composable
fun MenuDiaCardPreview() {
    RecetarioAppTheme(){
        MenuDiaCard(
            MenuDiaUI(
                menuDia = MenuDia(1),
                cena = null,
                comida = Receta(
                    nombre = "Pasta Carbonara",
                    tiempo = 25,
                    dificultad = Dificultad.MEDIA,
                    descripcion = "La clásica receta italiana elaborada con huevo, queso parmesano, panceta y pimienta negra. Cremosa y llena de sabor."
                )
            ),
            onMomentoClick = { }
        )
    }
}