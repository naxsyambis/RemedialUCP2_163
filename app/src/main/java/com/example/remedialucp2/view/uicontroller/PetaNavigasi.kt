package com.example.remedialucp2.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.remedialucp2.view.HalamanDetail
import com.example.remedialucp2.view.HalamanEdit
import com.example.remedialucp2.view.HalamanEntry
import com.example.remedialucp2.view.HalamanHome
import com.example.remedialucp2.view.HalamanTipeKamar
import com.example.remedialucp2.view.route.DestinasiDetail
import com.example.remedialucp2.view.route.DestinasiEdit
import com.example.remedialucp2.view.route.DestinasiEntry
import com.example.remedialucp2.view.route.DestinasiHome
import com.example.remedialucp2.view.route.DestinasiKategori
import com.example.remedialucp2.view.route.DestinasiPengarang

@Composable
fun PerpusApp(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {

        composable(
            route = DestinasiHome.route
        ) {
            HalamanHome(
                onTambah = {
                    navController.navigate(DestinasiEntry.route)
                },
                onDetail = { idJudul ->
                    navController.navigate(
                        DestinasiDetail.createRoute(idJudul)
                    )
                },
                onKategori = {
                    navController.navigate(DestinasiKategori.route)
                },
                onPengarang = {
                    navController.navigate(DestinasiPengarang.route)
                }
            )
        }

        composable(
            route = DestinasiEntry.route
        ) {
            HalamanEntry(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiDetail.route,
            arguments = listOf(
                navArgument(DestinasiDetail.ID_JUDUL) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanDetail(
                onEdit = { idJudul ->
                    navController.navigate(
                        DestinasiEdit.createRoute(idJudul)
                    )
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiEdit.route,
            arguments = listOf(
                navArgument(DestinasiEdit.ID_JUDUL) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanEdit(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiKategori.route
        ) {
            HalamanKategori(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiPengarang.route
        ) {
            HalamanPengarang(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}