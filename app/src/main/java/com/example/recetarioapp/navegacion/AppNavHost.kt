package com.example.recetarioapp.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.recetarioapp.model.entities.MenuDia
import com.example.recetarioapp.ui.screen.DetalleRecetaExploradaScreen
import com.example.recetarioapp.ui.screen.DetalleScreen
import com.example.recetarioapp.ui.screen.ExplorarScreen
import com.example.recetarioapp.ui.screen.HomeScreen
import com.example.recetarioapp.ui.screen.PerfilScreen
import com.example.recetarioapp.ui.screen.RecetaFormScreen
import com.example.recetarioapp.ui.screen.ListaRecetasScreen
import com.example.recetarioapp.ui.screen.MenuSemanalScreen
import com.example.recetarioapp.viewModel.MenuDiaUI
import com.example.recetarioapp.viewModel.RecetarioViewModel
import java.util.Calendar

object Rutas {
    const val HOME = "home"
    const val RECETAS = "recetas"
    const val DETALLE = "detalle/{recetaId}"
    const val PERFIL = "perfil"
    const val MENU = "menu"

    const val EXPLORAR = "explorar"
    const val DETALLE_EXPLORADA = "detalle_explorada"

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

    val listaRecetas by viewModel.listaRecetas.collectAsStateWithLifecycle()
    val menuSemanal by viewModel.menuSemanal.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.HOME,
        modifier = modifier
    ){
        composable(Rutas.HOME) {

            val today = (Calendar.getInstance().get(Calendar.DAY_OF_WEEK).toLong() + 5) % 7 + 1

            val menuHoy: MenuDiaUI = menuSemanal.find { it.menuDia.nDia == today } ?: MenuDiaUI( menuDia = MenuDia(today), null, null)

            HomeScreen(
                modifier = Modifier,
                recetas = listaRecetas,
                menuHoy = menuHoy,
                onFavRecetaClick = { navController.navigate(Rutas.detalleConId(it))}
            )
        }

        composable(Rutas.RECETAS) {
            ListaRecetasScreen(
                modifier = Modifier,
                recetas = listaRecetas,
                onRecetaClick = { navController.navigate(Rutas.detalleConId(it)) },
                onAnadirRecetaClick = { navController.navigate(Rutas.EXPLORAR) }

            )
        }

        composable (Rutas.PERFIL) {
            PerfilScreen(
                modifier = Modifier
            )
        }

        composable(Rutas.MENU) {
            MenuSemanalScreen(
                modifier = Modifier,
                listaRecetas = listaRecetas,
                menuSemanal = menuSemanal,
                onAsignar = { dia, momento, recetaId ->
                    viewModel.asignarRecetaMenu(dia, momento, recetaId)
                },
                onQuitar = { dia, momento ->
                    viewModel.quitarRecetaMenu(dia, momento)
                },
                onNuevaReceta = {
                    navController.navigate(Rutas.NUEVA_RECETA)
                }
            )
        }

        composable (
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("recetaId") { type = NavType.LongType })
        ) { arg ->

            val recetaId = requireNotNull(arg.arguments?.getLong("recetaId")) {"Falta la id de la receta"}

            val recetaFlow = remember(recetaId) { viewModel.getRecetaCompletaById(recetaId) }
            val receta by recetaFlow.collectAsStateWithLifecycle(initialValue = null)

            receta?.let {
                DetalleScreen(
                    modifier = Modifier,
                    recetaCompleta = it
                )
            }
        }

        composable(Rutas.EXPLORAR) {
            val explorarState by viewModel.explorarState.collectAsStateWithLifecycle()

            ExplorarScreen(
                modifier = Modifier,
                estado = explorarState,
                onBuscar = { viewModel.explorarRecetas(it) },
                onRecetaClick = {
                    viewModel.seleccionarRecetaExplorada(it)
                    navController.navigate(Rutas.DETALLE_EXPLORADA)
                },
                onCrearManualClick = { navController.navigate(Rutas.NUEVA_RECETA) }
            )
        }

        composable(Rutas.DETALLE_EXPLORADA) {
            val recetaExplorada by viewModel.recetaExploradaSeleccionada.collectAsStateWithLifecycle()

            //Si no hay receta seleccionada (p. ej. Android cerró la app en segundo plano), se vuelve a Explorar
            val receta = recetaExplorada
            if (receta != null) {
                DetalleRecetaExploradaScreen(
                    modifier = Modifier,
                    receta = receta
                )
            } else {
                LaunchedEffect(Unit) { navController.popBackStack() }
            }
        }

        composable (Rutas.NUEVA_RECETA){
            RecetaFormScreen(
                modifier = Modifier,
                onSaveClick = { receta, info, pasos ->
                    viewModel.guardarRecetaCompleta(
                        receta = receta,
                        info = info,
                        pasos = pasos,
                        onGuardada = {
                            navController.navigate(Rutas.detalleConId(it)) {
                                popUpTo(Rutas.NUEVA_RECETA) { inclusive = true}
                            }
                        }
                    )
                },
                onCancelarClick = { navController.popBackStack() },
                recetaInicial = null,
                infoInicial = null,
                pasosIniciales = emptyList()
            )
        }

        composable (
            route = Rutas.EDITAR_RECETA,
            arguments = listOf(navArgument("recetaId") { type = NavType.LongType })
        ){ arg ->

            val recetaId = requireNotNull(arg.arguments?.getLong("recetaId")) {"Falta la id de la receta"}

            val recetaFlow = remember(recetaId) { viewModel.getRecetaCompletaById(recetaId) }
            val receta by recetaFlow.collectAsStateWithLifecycle(initialValue = null)

            receta?.let {
                RecetaFormScreen(
                    modifier = Modifier,
                    onSaveClick = { recetaActualizada, info, pasos ->
                        viewModel.guardarRecetaCompleta(
                            receta = recetaActualizada,
                            info = info,
                            pasos = pasos,
                            onGuardada = { navController.popBackStack() }
                        )
                    },
                    onCancelarClick = { navController.popBackStack() },
                    recetaInicial = it.receta,
                    infoInicial = it.infoNutricional,
                    pasosIniciales = it.pasosOrdenados.map { paso -> paso.texto }
                )
            }
        }
    }
}