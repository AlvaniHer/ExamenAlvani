package com.example.hernandezmillan.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes: NavKey {

    @Serializable
    data object Login:Routes()

    @Serializable
    data object Home: Routes()

    @Serializable
    data object Registro: Routes()

}


