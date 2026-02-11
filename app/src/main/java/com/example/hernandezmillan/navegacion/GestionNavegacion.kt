package com.example.hernandezmillan.navegacion

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.hernandezmillan.ViewModel.ViewModel
import com.example.hernandezmillan.pantallas.HomeScreen
import com.example.hernandezmillan.pantallas.LoginScreen
import com.example.hernandezmillan.pantallas.RegistroScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun GestionNavegacion(){
    val auth= Firebase.auth
    val pilaNavegacion = rememberNavBackStack(Routes.Login) //se empieza en en login

    NavDisplay(
        backStack = pilaNavegacion,
        onBack = {pilaNavegacion.removeLastOrNull()},
        entryProvider = { key ->
            when(key){
                //Pantalla Login
                is Routes.Login -> NavEntry(key) {
                    val vm: ViewModel= viewModel()
                    LoginScreen(
                        auth=auth, //se pasa la firebase
                        viewModel = vm, //se pasa el viewmodel
                        onLoginOk = {
                            pilaNavegacion.add(Routes.Home) //si se hace bien el login va a home
                        },
                        navegaAHome = {pilaNavegacion.add(Routes.Home)}
                    )
                }
                // panatalla home
                is Routes.Home -> NavEntry(key) {
                    val vm: ViewModel = viewModel()
                    HomeScreen(
                        viewModel = vm,
                        navegaARegistro = { pilaNavegacion.add(Routes.Registro) },

                    )
                }
                is Routes.Registro -> NavEntry(key){
                    val vm: ViewModel=viewModel()
                    RegistroScreen(
                        viewModel=vm,
                        navegaAtras={pilaNavegacion.removeLastOrNull()}
                    )
                }
                else -> NavEntry(key){
                    Text("Error: Ruta no Encontrada")
                }
            }
        }
    )
}
