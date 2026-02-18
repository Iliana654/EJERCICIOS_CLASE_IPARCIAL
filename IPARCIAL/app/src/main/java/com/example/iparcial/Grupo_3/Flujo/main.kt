package com.example.iparcial.Grupo_3.Flujo

/* AUTORA ILIANA LICETH ZUNIGA**/

fun main()
{
    val control = ControlFlujo()
    println("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    control.ejemplo(numero)
}