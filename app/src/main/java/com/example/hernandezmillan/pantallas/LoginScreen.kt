package com.example.hernandezmillan.pantallas

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hernandezmillan.ViewModel.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.example.hernandezmillan.R


@Composable
fun LoginScreen(auth: FirebaseAuth, onLoginOk :() -> Unit,navegaAHome:() -> Unit,viewModel: ViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var muestraDialogoError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally, //Centra el texto de izquierda a derecha
        verticalArrangement = Arrangement.Center //Centra el contenido de arriba a abajo
    ) {
        Image(
            painter = androidx.compose.ui.res.painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .width(300.dp)
                .height(300.dp), // Altura fija para que no ocupe toda la pantalla
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )
        Text("Inicia Sesion", fontSize = 25.sp,)
        Spacer(Modifier.height(16.dp))
        //email
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                viewModel.validaremail(it) //verificar si es un email
            },
            label = { Text("Email") },
        )
        Spacer(Modifier.height(16.dp))
        //contraseña
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            //mostrar contador de caracteres
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation() // Para que no se vea la clave
        )
        Spacer(Modifier.height(16.dp))
        //boton de login
        Button(
            onClick = {
                // Validación básica antes de llamar a Firebase
                if (email.isNotEmpty() && password.isNotEmpty()) {

                    auth.signInWithEmailAndPassword(email, password)
                        .addOnSuccessListener {//esto es si el firebase esta escuchando y envia los datos para ver si estan en el
                            onLoginOk() //llama a la funcion de exito, si sale bien se le avisa a la navegacion
                        }
                        .addOnFailureListener { e -> // si el firebase no tiene esos datos
                            Log.e("FIREBASE_ERROR", "Error: ${e.message}")
                            muestraDialogoError = true
                        }
                } else {
                    muestraDialogoError = true //avisar que faltan campos
                }
            },
            modifier = Modifier
                .width(200.dp)  // Ancho específico
                .height(60.dp), // Alto específico
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Login", style = MaterialTheme.typography.titleLarge)
        }
    }
    // Diálogo de error (según la guía )
    if (muestraDialogoError) {
        AlertDialog(
            onDismissRequest = { muestraDialogoError = false },
            confirmButton = {
                TextButton(onClick = { muestraDialogoError = false }) { Text("OK") }
            },
            title = { Text("Error") },
            text = { Text("Usuario o contraseña incorrectos") }
        )
    }
}