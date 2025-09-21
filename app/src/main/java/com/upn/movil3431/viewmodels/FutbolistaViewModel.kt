package com.upn.movil3431.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.upn.movil3431.entities.Futbolista

class FutbolistaViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    val futbolistas = mutableStateListOf<Futbolista>()

    fun addFutbolista(nombre: String, nacionalidad: String, equipo: String) {
        val nuevo = Futbolista(nombre, nacionalidad, equipo)
        db.collection("futbolistas").add(nuevo)
    }

    fun loadFutbolistas() {
        db.collection("futbolistas").addSnapshotListener { snapshot, _ ->
            futbolistas.clear()
            snapshot?.forEach { doc ->
                futbolistas.add(doc.toObject(Futbolista::class.java))
            }
        }
    }
}
