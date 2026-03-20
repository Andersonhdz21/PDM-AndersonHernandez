package com.example.labo1

import org.junit.Test

class Estudiante(
    val nombre: String,
    val carnet: String,
    val asignatura: String
)

class EstudianteTest {

    @Test
    fun probarPasarLista() {
        //PDM
        val est1 = Estudiante("Anderson Hernandez", "00111522",
            "Programación de Dispositivos Móviles")
        val est2 = Estudiante("Alejandro Alvarenga", "00111523",
            "Programación de Dispositivos Móviles")
        val est3 = Estudiante("Daniel Sermeno", "00111523",
            "Programación de Dispositivos Móviles")

        //A#
        val est4 = Estudiante("Diego Alvarenga", "00102422",
            "Análisis Numérico")
        val est5 = Estudiante("Diego Alas", "00121522",
            "Análisis Numérico")
        val est6 = Estudiante("Lindsey Diaz", "00207722",
            "Análisis Numérico")
        val est7 = Estudiante("Raul Caprile", "00105522",
            "Análisis Numérico")

        // lista ciclo01
        val ciclo01 = listOf(est1, est2, est3, est4, est5, est6, est7)
        println("--- Pasando lista: Programación de Dispositivos Móviles ---")

        //usando .filter
        val alumnosMoviles = ciclo01.filter { estudiante ->
            estudiante.asignatura == "Programación de Dispositivos Móviles"
        }

        if (alumnosMoviles.isEmpty()) {
            println("No hay alumnos inscritos en esta materia.")
        } else {
            for (alumno in alumnosMoviles) {
                println("Estudiante: ${alumno.nombre} | Carnet: ${alumno.carnet}")
            }
        }
        println("---------------------------------------------------------")
    }
}