package com.example.iparcial.Grupo_3.If

/* AUTORA ILIANA LICETH ZUNIGA**/

fun main()
{
    val evaluador = Evaluador()
    println("Ingrese un numero: ")
    val numero = readLine()!!.toInt()

    val resultado = evaluador.evaluarNumero(numero)

    println(resultado)
}