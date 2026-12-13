package com.mamen.fitnessapp

import com.mamen.fitnessapp.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalcularIMCTest {
    @Test
    fun calcularIMCPesNormal() {
        val pesActual = 75.0
        val alçada = 175
        val imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(24.49, imc, 0.1)
    }

    @Test
    fun calcularIMCPesInferiorCero() {
        val pesActual = -1.0
        val alçada = 175
        val imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(0.0, imc, 0.1)
    }

    @Test
    fun calcularIMCAlsadaInferiorCero() {
        val pesActual = 75.0
        val alsada = -1
        val imc = CalcularIMC.calcularIMC(pesActual, alsada)
        assertEquals(0.0, imc, 0.1)
    }

    @Test
    fun calcularIMCPesZero() {
        val imc = CalcularIMC.calcularIMC(0.0, 175)
        assertEquals(0.0, imc, 0.01)
    }

    @Test
    fun calcularIMCAlsadaZero() {
        val imc = CalcularIMC.calcularIMC(70.0, 0)
        assertEquals(0.0, imc, 0.01)
    }
}