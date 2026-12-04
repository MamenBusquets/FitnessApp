package com.mamen.fitnessapp.tools

import kotlin.math.round

class CalcularIMC {
    companion object {
        fun calcularIMC(pesActual: Double, alsada: Int): Double {

            if(pesActual <= 0.0 || alsada <= 0){return 0.0}
            var alsadaMetres = alsada.toDouble() / 100
            return round(pesActual / (alsadaMetres * alsadaMetres) * 100) / 100
        }
    }
}