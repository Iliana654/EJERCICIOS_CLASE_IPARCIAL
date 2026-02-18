package com.example.iparcial.Grupo_1

/* AUTORA ILIANA LICETH ZUNIGA**/

class Rectangulo(val base: Double, val altura: Double) {

    fun calcularArea(): Double {
        return base * altura
    }
}

fun main() {
    val rect = Rectangulo(5.0, 3.0)
    println("El área es: ${rect.calcularArea()}")
}