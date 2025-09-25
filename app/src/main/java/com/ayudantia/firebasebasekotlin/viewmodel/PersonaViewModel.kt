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
import java.util.UUID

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
    fun agregarPersonas(persona: Persona){
        persona.id= UUID.randomUUID().toString()
        viewModelScope.launch(Dispatchers.IO){
            try {
                db.collection("personas")
                    .document(persona.id)
                    .set(persona).await()
                listaMutablePersonas.postValue(
                    listaMutablePersonas.value?.plus(persona)
                )
            }
            catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun actualizarPersona(persona: Persona){
        viewModelScope.launch(Dispatchers.IO){
            try {
                db.collection("personas")
                    .document(persona.id)
                    .update(persona.toMap())
                    .await()
                listaMutablePersonas.postValue(
                    listaMutablePersonas.value?.map {
                        if(it.id==persona.id) persona else it
                    }
                )
            }
            catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun borrarPersona(id: String){
        viewModelScope.launch(Dispatchers.IO){
            try {
                db.collection("personas")
                    .document(id)
                    .delete().await()
                listaMutablePersonas.postValue(
                    listaMutablePersonas.value?.filter {
                        it.id!=id
                    }
                )
            }
            catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}