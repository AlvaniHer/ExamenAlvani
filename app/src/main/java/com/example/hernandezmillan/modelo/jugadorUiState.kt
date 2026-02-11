package com.example.hernandezmillan.modelo

data class jugadorUiState(
    val email: String="",
    val contrasena: String ="",
    val emailError: Boolean=false
)
data class  jugador(
    var id: String="",
    val nombre:String="",
    val numero: Int=0,
    val nacionalidad: String="",
    val posicion:String="",
    val urlImagen:String="",

)