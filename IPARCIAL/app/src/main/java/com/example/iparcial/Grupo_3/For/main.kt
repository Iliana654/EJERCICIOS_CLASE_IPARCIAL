package com.example.iparcial.Grupo_3.For

/* AUTORA ILIANA LICETH ZUNIGA**/

fun  main(){

    val contador = Contador()
    println("Ingrese un numero:")
    val numero = readLine()!!.toInt()

    contador.contar(numero)
}