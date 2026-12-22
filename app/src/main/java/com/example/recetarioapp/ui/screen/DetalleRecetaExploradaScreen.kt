package com.example.recetarioapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.R
import com.example.recetarioapp.model.dataClass.RecetaExplorada
import com.example.recetarioapp.ui.components.PasosRecetaCard
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

@Composable
fun DetalleRecetaExploradaScreen(
    modifier: Modifier,
    receta: RecetaExplorada
){
    //Abre un enlace fuera de la app (navegador o app de YouTube)
    val uriHandler = LocalUriHandler.current

    val origen = listOfNotNull(receta.categoria, receta.pais).joinToString(" · ")

    Column(
        modifier = modifier,
    ) {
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

                if (origen.isNotEmpty()) {
                    Text(
                        text = origen,
                        style = MaterialTheme.typography.headlineSmall,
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
                    text = "Receta de TheMealDB. Al guardarla podrás completar el tiempo, la dificultad y la información nutricional.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                receta.youtube?.let { url ->
                    OutlinedButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { uriHandler.openUri(url) }
                    ) {
                        Text("Ver vídeo en YouTube")
                    }
                }

                PasosRecetaCard(
                    modifier = Modifier,
                    pasos = receta.pasos
                )
            }
        }
    }
}

@Preview
@Composable
fun DetalleRecetaExploradaScreenPreview(){
    RecetarioAppTheme{
        DetalleRecetaExploradaScreen(
            modifier = Modifier,
            receta = RecetaExplorada(
                nombre = "Chicken Handi",
                categoria = "Chicken",
                pais = "India",
                imagen = null,
                youtube = "https://www.youtube.com/watch?v=IO0issT0Rmc",
                pasos = listOf(
                    "Take a large pot or wok and heat the oil in it.",
                    "Add sliced onion and fry them until deep golden brown.",
                    "Add the chicken and cook until it is done."
                )
            )
        )
    }
}
