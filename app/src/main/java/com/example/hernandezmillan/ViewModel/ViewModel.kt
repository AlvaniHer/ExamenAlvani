package com.example.hernandezmillan.ViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.hernandezmillan.modelo.jugador
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class ViewModel: ViewModel(){
    //boolean para el error
    private val _emailError = MutableStateFlow(false)
    val emailError = _emailError.asStateFlow()

    private val db= Firebase.firestore //estado para el firestore
    private val jugadorCollection=db.collection("productos")
    private val _jugadores= MutableStateFlow <List<jugador>>(emptyList())
    val jugadores: StateFlow<List<jugador>> = _jugadores.asStateFlow() 


    fun validaremail(email: String){
        //si el email no tiene @ no es un correo
        if (email.isEmpty()) {
            _emailError.value = false // Si está vacío
        } else {
            _emailError.value = !email.contains("@")
        }

    }

    init {
        obtenerJugador()
    }
    private fun obtenerJugador() {
        //escucha cambios en tiempo real
        jugadorCollection.addSnapshotListener{ snapshot, error -> //mira la coleccion de productos contantemente
            if(error != null){//si falla
                return@addSnapshotListener
            }
            if(snapshot != null){ //si no hay error
                val jugadoresList=snapshot.documents.mapNotNull{ doc -> //recupera los datos de firebase (doc (uno a uno)) y los convierte al modelo producto
                    val  jugador =doc.toObject(jugador::class.java) //el producto se convierte en el modelo producto
                    jugador?.id=doc.id //id generado automaticamente por firebase
                    jugador
                }
                _jugadores.value=jugadoresList //pasa a la lista de jugador
            }

        }
    }
    // Función para el boton de añadir jugador
    fun añadirJugador(nombre:String, numero:Int, urlImagen:String,nacionalidad:String, posicion:String) {
        val jugador= jugador(nombre=nombre, numero=numero, nacionalidad = nacionalidad, posicion=posicion, urlImagen = urlImagen)
        jugadorCollection.add(jugador)
            .addOnFailureListener { e ->
                Log.e("Error Firebase", "Error al guardar: ${e.message}",e)
            }
            .addOnSuccessListener {  }
            .addOnCompleteListener {  }
    }
    fun eliminarJugador(jugadorId: String) {
        jugadorCollection.document(jugadorId)
            .delete()
            .addOnSuccessListener {
                Log.i("Firebase", "Borrado correcto")
            }
            .addOnFailureListener { e ->
                Log.e("Error Firebase", "Error al eliminar: ${e.message}", e)
            }
    }

}

