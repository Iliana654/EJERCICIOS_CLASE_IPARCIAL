package com.example.iparcial.Grupo_3.IfElse

/* AUTORA ILIANA LICETH ZUNIGA**/

class mayorEdad{

    fun verificarEdad (edad: Int): String
    {
        if (edad >= 18){
            return "Eres mayor de edad"
        }
        else{
            return "Eres menor de edad"
        }
    }
}