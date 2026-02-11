package com.example.hernandezmillan.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hernandezmillan.ViewModel.ViewModel

@Composable
fun RegistroScreen(viewModel: ViewModel = viewModel(),navegaAtras: () -> Unit ){
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        val jugador by viewModel.jugadores.collectAsState()
        var nombre by remember {mutableStateOf("")}
        var numero by remember { mutableStateOf("") }
        var nacionalidad by remember { mutableStateOf("") }
        var posicion by remember { mutableStateOf("") }
        var urlImagen by remember { mutableStateOf("") }
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            //titulo
            Text(
                text = "Nuevo jugador",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                    value = numero,
                onValueChange = { numero = it },
                label = { Text("Numero") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = posicion,
                onValueChange = { posicion = it },
                label = { Text("Posicion") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = nacionalidad,
                onValueChange = { nacionalidad = it },
                label = { Text("Nacionalidad") },
                modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = posicion,
                onValueChange = { posicion = it },
                label = { Text("Posicion") },
                modifier = Modifier.fillMaxWidth())

            OutlinedTextField(
                value = urlImagen,
                onValueChange = { urlImagen = it },
                label = { Text("URL Imagen") },
                modifier = Modifier.fillMaxWidth())

            //boton añadir jugador
            Button(
                onClick = {
                    val numeroConvertido = numero.toIntOrNull()
                    if (nombre.isNotBlank() && numeroConvertido != null){
                        viewModel.añadirJugador(nombre, numeroConvertido, posicion, nacionalidad, urlImagen)
                        navegaAtras()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Añadir Jugador" )
            }
            Button(
                onClick ={
                    navegaAtras()
                    },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar" )
            }
        }
    }
}