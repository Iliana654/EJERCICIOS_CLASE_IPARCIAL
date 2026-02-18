package com.example.iparcial.Grupo_1

/* AUTORA: Iliana Liceth Zuniga.**/

class Persona(val nombre:String, val edad: Int){
    val mensaje = "Hola, mi nombre es" + nombre + "y tengo $edad anios."
}

fun main(){
    val Persona = Persona("Tomy", 20)
    println(Persona.mensaje)
}