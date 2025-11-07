package com.example.questnavigastugas_059

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class Navigasi {
    Welcome,
    ListPeserta,
    FormPendaftaran
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Welcome.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Navigasi.Welcome.name) {
                WelcomeScreen(
                    onNextClick = { navController.navigate(Navigasi.ListPeserta.name)}
                )
            }
            composable(route = Navigasi.ListPeserta.name) {
                ListPesertaScreen(
                    onAddClick = { navController.navigate(Navigasi.FormPendaftaran.name)},
                    onBackClick = { navController.popBackStack(Navigasi.Welcome.name, false)}
                )
            }
            composable(route = Navigasi.FormPendaftaran.name) {
                FormPendaftaranScreen(
                    onSubmitClick = {
                        navController.popBackStack(Navigasi.ListPeserta.name, false)
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
