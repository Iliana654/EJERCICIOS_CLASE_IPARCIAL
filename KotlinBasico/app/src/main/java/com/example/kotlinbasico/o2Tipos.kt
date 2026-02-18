package com.example.kotlinbasico

fun main(){

    //booleanas

    val soyPatepluma = true
    println("Soy patepluma? $soyPatepluma")

    println("Numeros Enteros")

    var entero: Int = 120

    println("Valor de la variable entero: $entero")

    val milisegundos: Long = 21_474_836_471L

    println("Valor de la variable milisegundos: $milisegundos")

    println("Numeros Decimales")

    val pi: Float= 3.141592F
    println("Número Pi: $pi")

    println("Cadena de caracteres:")

    val nombre: String = "Carlos"
    println("Valor de la variable nombre: $nombre")

    val casosEspeciales: String = "Hola, soy \"n\" Carlos"

    println("$casosEspeciales")

    println("Concatenacion")

    println("Ingresa tu nombre:")

    val name= readln()
    println("Hola $name")
    println("Hola" +name)

    print("NULABILIDAD")

    var sobreNombre: String?= null
    sobreNombre="Lily"
    println("la longitud de sobrenombre es ${sobreNombre!!.length}")
    sobreNombre= null
    println("la longitud de sobrenombre es ${sobreNombre?.length}")

}