package com.example.recetarioapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.dataClass.RecetaExplorada
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

@Composable
fun RecetaExploradaCard (
    modifier: Modifier,
    receta: RecetaExplorada,
    onClick: () -> Unit
){
    //Categoría y país pueden llegar a null: solo se muestran los que haya
    val origen = listOfNotNull(receta.categoria, receta.pais).joinToString(" · ")

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        onClick = { onClick() }
    ) {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier.size(52.dp),
                painter = painterResource(R.drawable.image_mockup),
                contentDescription = "Imagen Receta"
            )

            Column() {
                Text(
                    text = receta.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                if (origen.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = origen,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RecetaExploradaCardPreview (){
    RecetarioAppTheme {
        RecetaExploradaCard(
            modifier = Modifier,
            receta = RecetaExplorada(
                nombre = "Chicken Handi",
                categoria = "Chicken",
                pais = "India",
                imagen = null,
                youtube = null,
                pasos = listOf("Take a large pot or wok and heat the oil in it.")
            ),
            onClick = { }
        )
    }
}
