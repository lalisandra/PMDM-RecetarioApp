package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.InfoNutricional
import com.example.recetarioapp.model.entities.PasoReceta
import com.example.recetarioapp.model.entities.Receta
import com.example.recetarioapp.model.relations.RecetaCompleta
import com.example.recetarioapp.ui.components.InfoRecetaCard
import com.example.recetarioapp.ui.components.PasosRecetaCard
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

@Composable
fun DetalleScreen(
    modifier: Modifier,
    recetaCompleta: RecetaCompleta
){
    Column(
        modifier = modifier,
    ) {
        val receta = recetaCompleta.receta
        val info = recetaCompleta.infoNutricional
        val pasos = recetaCompleta.pasos

        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Image(
                    modifier = Modifier
                        .height(200.dp)
                        .aspectRatio(1f)
                        .align(Alignment.CenterHorizontally),
                    painter = painterResource(R.drawable.image_mockup),
                    contentDescription = "Imagen Receta"
                )

                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = receta.nombre,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    maxLines = 2,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        modifier = Modifier.size(48.dp),
                        painter = painterResource(R.drawable.timer_mockup),
                        contentDescription = "Tiempo"
                    )

                    Text(
                        text = ": ${receta.tiempo}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer)

                    Spacer(modifier = Modifier.width(16.dp))

                    Image(
                        modifier = Modifier.size(48.dp),
                        painter = painterResource(R.drawable.difficulty_mockup),
                        contentDescription = "Dificultad"
                    )

                    Text(text = ": ${receta.dificultad}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

            }

        }
        Surface(
            modifier = Modifier
                .fillMaxSize()
        ){
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = receta.descripcion,
                    style = MaterialTheme.typography.bodyLarge
                )
                InfoRecetaCard(
                    modifier = Modifier,
                    info = info
                )
                PasosRecetaCard(
                    modifier = Modifier,
                    pasos = pasos.map { it.texto }
                )
            }


        }

    }

}

@Preview
@Composable
fun DetalleScreenPreview(){
    RecetarioAppTheme{
        DetalleScreen(
            modifier = Modifier,
            recetaCompleta =
                RecetaCompleta(
                    receta = Receta(
                        id = 1,
                        nombre = "Pasta Carbonara",
                        tiempo = 25,
                        dificultad = Dificultad.MEDIA,
                        descripcion = "La clásica receta italiana elaborada con huevo, queso parmesano, panceta y pimienta negra. Cremosa y llena de sabor."
                    ),
                    infoNutricional = InfoNutricional(
                        recetaId = 1,
                        calorias = 367.0,
                        grasas = 46.0,
                        hidratos = 8.5,
                        proteinas = 98.0
                    ),
                    pasos = listOf(
                        PasoReceta(recetaId = 1, orden = 1, texto = "Cocer la pasta en abundante agua con sal."),
                        PasoReceta(recetaId = 1, orden = 2, texto = "Dorar la panceta en una sartén sin aceite."),
                        PasoReceta(recetaId = 1, orden = 3, texto = "Batir los huevos con el parmesano y la pimienta."),
                        PasoReceta(recetaId = 1, orden = 4, texto = "Mezclar todo fuera del fuego para que la salsa quede cremosa.")
                    )
                )
        )
    }
}