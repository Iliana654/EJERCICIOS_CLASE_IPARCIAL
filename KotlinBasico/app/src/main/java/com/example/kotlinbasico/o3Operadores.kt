package com.example.kotlinbasico

fun main()
{
    println("Operador Elvis")

    var version: Int?=3
    println("La version actual es $version")

    version=null
    println("La version de Andorid es: $version")
    println("La version de Andorid es: ${version?: 1}")

    println("Operadores Aritmeticos")
    println("Ingresa el Primer numero: ")
    val num1= readln().toInt()
    println("Ingresa el Segundo numero: ")
    val num2= readln().toInt()
    println("La suma es: ${num1+num2}")

    println("Operadores de incremento")
    var x: Int= 10
    var xmas = x++
    var xmenos = --x
    println(xmas)
    println(xmenos)

    println("Operadores de igualdad")

    var esIgual: Boolean = (3==3)

    println(esIgual)

    var noEsIgual: Boolean = (3!=2)

    println(noEsIgual)

    println("Operadores logicos")

    val valorO=(1==1 || 1==5)
    println("or: $valorO")

    val valorY=(1==1 && 1==5)
    println("and: $valorY")

    val valorMenoroigualque =(1<=2)
    println("menor o igual que: $valorMenoroigualque")

    val valorMayoroigualque =(1>=2)
    println("mayor o igual que: $valorMayoroigualque")

    val valorMenorque =(1<2)
    println("menor que: $valorMenorque")

    val valorMayorque =(1>2)
    println("mayor que: $valorMayorque")

}//main