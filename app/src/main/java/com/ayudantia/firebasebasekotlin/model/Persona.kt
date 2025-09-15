package com.ayudantia.firebasebasekotlin.model

data class Persona(
    var id:String="",
    var nombre:String="",
    var apellido:String="")
{
    fun toMap(): Map<String, String>{
        return mapOf(
            "nombre" to nombre,
            "apellido" to apellido
        )
    }
}