package com.example.labo1

import org.junit.Test

class Calculadora(
    // Inmutables (val): Una vez fabricada, la marca y sus años de vida útil no cambian
    val marca: String,
    val anosDeVida: Int,
    // Mutable (var): El precio puede subir o bajar
    var precio: Double
) {

    fun sumar(a: Double, b: Double): Double {
        return a + b
    }

    fun restar(a: Double, b: Double): Double {
        return a - b
    }

    fun multiplicar(a: Double, b: Double): Double {
        return a * b
    }

    fun dividir(a: Double, b: Double): String {
        if (b == 0.0) {
            return "Syntax Error"
        }
        val resultado = a / b
        return resultado.toString()
    }
}

class CalculadoraTest {

    @Test
    fun probarCalculadora() {
        val miCalculadora = Calculadora(
            marca = "Casio",
            anosDeVida = 5,
            precio = 20.99
        )

        println("\t--- Calculadora marca: ${miCalculadora.marca} ---")
        println("\tPrecio de lanzamiento: $${miCalculadora.precio}")
        println("\n")

        // operaciones básicas
        println("Suma 5.5 + 3.2: ${miCalculadora.sumar(5.5, 3.2)}")
        println("Resta 10.0 - 4.5: ${miCalculadora.restar(10.0, 4.5)}")
        println("Multiplicación 6.0 * 2.0: ${miCalculadora.multiplicar(6.0, 2.0)}")

        // divisiones
        println("División normal 10.0 entre 2.0: ${miCalculadora.dividir(10.0, 2.0)}")

        // caso crítico
        println("División por cero 10.0 entre 0.0: ${miCalculadora.dividir(10.0, 0.0)}")
    }
}