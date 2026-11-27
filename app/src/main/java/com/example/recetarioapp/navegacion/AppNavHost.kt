package com.example.recetarioapp.navegacion

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.recetarioapp.model.Entities.Receta
import com.example.recetarioapp.ui.screen.DetalleScreen
import com.example.recetarioapp.ui.screen.HomeScreen
import com.example.recetarioapp.ui.screen.PerfilScreen
import com.example.recetarioapp.ui.screen.RecetaFormScreen
import com.example.recetarioapp.ui.theme.screen.ListaRecetasScreen
import com.example.recetarioapp.viewModel.RecetarioViewModel
import kotlinx.coroutines.flow.StateFlow

object Rutas {
    const val HOME = "home"
    const val RECETAS = "recetas"
    const val DETALLE = "detalle/{recetaId}"
    const val PERFIL = "perfil"

    const val NUEVA_RECETA = "nueva_receta"

    const val EDITAR_RECETA = "editar_receta/{recetaId}"

    fun detalleConId(recetaId: Long) = "detalle/$recetaId"
    fun recetaFormConId(recetaId: Long) = "editar_receta/$recetaId"
}

@Composable
fun AppNavHost (
    navController: NavHostController,
    modifier: Modifier
){

    val viewModel: RecetarioViewModel = viewModel()
    val listarecetas by viewModel.listaRecetas.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.HOME,
        modifier = modifier
    ){
        composable(Rutas.HOME) {
            HomeScreen(
                modifier = Modifier,
                recetas = listarecetas,
                onFavRecetaClick = { navController.navigate(Rutas.detalleConId(it))}
            )
        }

        composable(Rutas.RECETAS) {
            ListaRecetasScreen(
                modifier = Modifier,
                recetas = listarecetas,
                onRecetaClick = { navController.navigate(Rutas.detalleConId(it)) },
                onNuevaRecetaClick = { navController.navigate(Rutas.NUEVA_RECETA) }

            )
        }

        composable (Rutas.PERFIL) {
            PerfilScreen(
                modifier = Modifier
            )
        }

        composable (
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("recetaId") { type = NavType.LongType })
        ) { arg ->

            val recetaId = requireNotNull(arg.arguments?.getLong("recetaId")) {"Falta la id de la receta"}

            val recetaFlow = remember(recetaId) { viewModel.getRecetaId(recetaId) }
            val receta by recetaFlow.collectAsStateWithLifecycle(initialValue = null)

            receta?.let {
                DetalleScreen(
                    modifier = Modifier,
                    receta = it
                )
            } ?: Text("Receta no encontrada")
        }

        composable (Rutas.NUEVA_RECETA){
            RecetaFormScreen(
                modifier = Modifier,
                onSaveClick = {
                    viewModel.crearReceta(
                        receta = it,
                        onGuardada = {
                            navController.navigate(Rutas.detalleConId(it)) {
                                popUpTo(Rutas.NUEVA_RECETA) { inclusive = true}
                            }
                        }
                    )
                },
                onCancelarClick = { navController.popBackStack() },
                recetaInicial = null
            )
        }

        composable (
            route = Rutas.EDITAR_RECETA,
            arguments = listOf(navArgument("recetaId") { type = NavType.LongType })
        ){ arg ->

            val recetaId = requireNotNull(arg.arguments?.getLong("recetaId")) {"Falta la id de la receta"}

            val recetaFlow = remember(recetaId) { viewModel.getRecetaId(recetaId) }
            val receta by recetaFlow.collectAsStateWithLifecycle(initialValue = null)

            receta?.let {
                RecetaFormScreen(
                    modifier = Modifier,
                    onSaveClick = { recetaActualizada ->
                        viewModel.guardarReceta(recetaActualizada)
                        navController.popBackStack()
                    },
                    onCancelarClick = { navController.popBackStack() },
                    recetaInicial = it
                )
            } ?: Text("Receta no encontrada")
        }
    }
}