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
import com.example.questnavgasi_tugas_059.view.ListPesertaScreen
import com.example.questnavigasitugas_067.view.FormPendaftaranScreen
import com.example.questnavigastugas_059.View.WelcomeScreen

enum class Navigasi {
    Welcome,
    List,
    Form
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {
    Scaffold { isiRuang ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Welcome.name,
            modifier = Modifier.padding(isiRuang)
        ) {
            composable(route = Navigasi.Welcome.name) {
                WelcomeScreen(
                    onNextClick = {
                        navController.navigate(Navigasi.List.name)
                    }
                )
            }
            composable(route = Navigasi.List.name) {
                ListPesertaScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onNextClick = {
                        navController.navigate(Navigasi.Form.name)
                    }
                )
            }
            composable(route = Navigasi.Form.name) {
                FormPendaftaranScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onSubmit = {
                        navController.popBackStack(Navigasi.List.name, inclusive = false)
                    }
                )
            }
        }
    }
}