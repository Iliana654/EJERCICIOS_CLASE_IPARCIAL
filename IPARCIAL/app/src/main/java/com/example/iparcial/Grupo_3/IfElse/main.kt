package com.example.iparcial.Grupo_3.IfElse

/* AUTORA ILIANA LICETH ZUNIGA**/

fun main()
{
    val persona = mayorEdad()
    println("Ingrese su edad: ")
    val edad = readLine()!!.toInt()
    val resultado = persona.verificarEdad(edad)
    println(resultado)
}