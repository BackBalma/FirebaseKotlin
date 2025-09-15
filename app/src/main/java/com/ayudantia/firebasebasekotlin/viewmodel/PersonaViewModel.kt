package com.ayudantia.firebasebasekotlin.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayudantia.firebasebasekotlin.model.Persona
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class PersonaViewModel : ViewModel(){
    private val db= Firebase.firestore
    private var listaMutablePersonas = MutableLiveData<List<Persona>>(emptyList())
    var listaPersonas: LiveData<List<Persona>> = listaMutablePersonas

    init {
        obtenerPersonas()
    }

    fun obtenerPersonas(){
        viewModelScope.launch (Dispatchers.IO){
            try {
                val resultado = db
                    .collection("personas").get().await()
                val personas = resultado.documents.mapNotNull {
                    it.toObject(Persona::class.java)
                }
                listaMutablePersonas.postValue(personas)
            }
            catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}