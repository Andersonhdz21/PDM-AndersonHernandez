package com.example.labo1

import org.junit.Test

class Computadora(
    var procesador: String,
    var ramGB: Int,
    var almacenamientoGB: Int,
    var sistemaOperativo: String,
    var programasInstalados: List<String>
) {
    // Variable interna para controlar el estado:
    var estaEncendida: Boolean = false

    fun encender() {
        if (!estaEncendida) {
            estaEncendida = true
            println("¡Bienvenido!")
        } else {
            println("La computadora ya estaba encendida.")
        }
    }

    fun apagar() {
        if (estaEncendida) {
            estaEncendida = false
            println("Cerrando sesión... La computadora se ha apagado.")
        } else {
            println("La computadora ya está apagada.")
        }
    }

    fun actualizarRAM(nuevaRam: Int) {
        ramGB = nuevaRam
        println("La memoria RAM se ha actualizado a $ramGB GB.")
    }

    fun actualizarAlmacenamiento(nuevoAlmacenamiento: Int) {
        almacenamientoGB = nuevoAlmacenamiento
        println("El almacenamiento se ha cambiado a $almacenamientoGB GB.")
    }

    fun cambiarOS(nuevoOS: String) {
        sistemaOperativo = nuevoOS
        println("El sistema operativo ahora es $sistemaOperativo.")
    }

    fun mostrarProgramasActuales() {
        println("\n--- Buscando programas del 2026 ---")

        // funcion .filter
        val programasRecientes = programasInstalados.filter { programa ->
            programa.contains("2026")
        }

        if (programasRecientes.isEmpty()) {
            println("No se encontraron programas de este año.")
        } else {
            for (programa in programasRecientes) {
                println("- $programa")
            }
        }
        println("-----------------------------------\n")
    }
}

// Testeo con @Test:
class ComputadoraTest {

    @Test
    fun probarLogicaDeComputadora() {
        val listaDeProgramas = listOf(
            "Android Studio 2026",
            "Notion 2026",
            "Photoshop 2023",
            "Max 2025",
            "Spotify 2017",
            "Word 2021"
        )

        val miPC = Computadora(
            procesador = "Intel Core i7",
            ramGB = 16,
            almacenamientoGB = 512,
            sistemaOperativo = "macOS",
            programasInstalados = listaDeProgramas
        )

        // acciones:
        miPC.encender()
        miPC.encender() //validando que no se "enciende 2 veces"
        miPC.mostrarProgramasActuales()
        println("Actualizando equipo...\n")
        miPC.actualizarRAM(32)
        miPC.actualizarAlmacenamiento(nuevoAlmacenamiento = 1024)
        miPC.cambiarOS("MacOs Tahoe")
        println("\n")
        miPC.apagar()
        miPC.apagar() //validando que no se "apague 2 veces"
    }
}