package com.example.recetarioapp.navegacion

import androidx.compose.foundation.Image
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.recetarioapp.R
import com.example.recetarioapp.viewModel.RecetarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppTopBar (
    navController: NavController
) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val recetaId = navBackStackEntry?.arguments?.getLong("recetaId")
    //Si estoy en una ruta con recetaId en su ruta lo extrae, si no, es null

    val viewModel: RecetarioViewModel = viewModel()

    TopAppBar(
        title = {
            Text(
                text = when (currentRoute) {
                    Rutas.HOME -> "Recetario App"
                    Rutas.DETALLE -> "Receta"
                    Rutas.PERFIL -> "Mi perfil"
                    Rutas.RECETAS -> "Todas mis recetas"
                    Rutas.NUEVA_RECETA -> "Nueva Receta"
                    Rutas.EDITAR_RECETA -> "Editar Receta"
                    else -> ""
                },
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        },
        navigationIcon = {
            if(currentRoute != Rutas.HOME) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Image(
                        painter = painterResource(R.drawable.arrow_back),
                        contentDescription = "Volver",
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer)
                    )
                }
            }
        },
        actions = {
            if(currentRoute == Rutas.DETALLE && recetaId != null) {
                IconButton( onClick = { navController.navigate(Rutas.recetaFormConId(recetaId)) } ) {
                    Icon(painter = painterResource(R.drawable.edit_icon), contentDescription = "edit" )
                }
                IconButton(
                    onClick = {
                        if (!navController.popBackStack(Rutas.RECETAS, inclusive = false)) {
                            navController.navigate(Rutas.RECETAS) {
                                popUpTo(Rutas.DETALLE) { inclusive = true}
                            }
                        }
                        viewModel.deleteReceta(recetaId)
                    }
                ) {
                    Icon(painter = painterResource(R.drawable.delete_icon), contentDescription = "delete" )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )

}