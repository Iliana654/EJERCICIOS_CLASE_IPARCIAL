package com.example.iparcial.Grupo_3.Flujo

/* AUTORA ILIANA LICETH ZUNIGA**/

class ControlFlujo {

    fun ejemplo(numero: Int) {
        //RETURN: termina la función si el numero es negativo
        if (numero < 0) {
            println("Numero invalido")
            return
        }
        for (i in 1..numero) {
            //CONTINUE: salta el numero 5
            if (i == 5) {
                println("Se salto el 5")
                continue
            }
            // BREAK: detiene el ciclo en el 8
            if (i == 8) {
                println("Se detuvo en el 8")
                break

            }

            println("Numero: $i")
        }

        println("Fin del programa")
    }
}