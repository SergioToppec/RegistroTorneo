package com.example.variables92

/**
 * Project: Variables92
 * From: com.example.variables92
 * Created by: sergi
 * On: 23/06/2026
 * All rights reserved: 2026
 */

 fun mostrarMenu() {
    println("\n==== Torneo videojuegos ===")
    println("1. Registrar participante")
    println("2. Registrar puntos")
    println("3. Consultar participante")
    println("4. Mostrar estadísticas del torneo")
    println("5. Finalizar programa")
    println("6. Participantes destacados")
    println("Seleccione una opción:")
}
fun existeParticipante(nombre: String, participantes: MutableList<String>): Int {
    for (i in participantes.indices) {
        if (participantes[i].equals(nombre, ignoreCase = true)) {
            return i
        }
    }
    return -1
}

fun obtenerCategoria(puntos: Int): String {
    return when {
        puntos >= 1000 -> "Leyenda"
        puntos in 500..999 -> "Experto"
        puntos in 200..499 -> "Competidor"
        else -> "Novato"
    }
}

fun main() {
    val participantes = mutableListOf<String>()
    val puntos = mutableListOf<MutableList<Int>>()

    var opcion = 0

    while (opcion != 5) {
        mostrarMenu()
        // Validación básica para evitar caída por entrada de texto no numérico
        opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                println("==========")
                println("Registrar participante: ")
                println("Nombre: ")
                val nombre = readln().trim()

                if (nombre.isBlank()) {
                    println("Error: El nombre no puede estar vacío.")
                    continue
                }

                if (existeParticipante(nombre, participantes) != -1) {
                    println("Error: El participante ya está registrado.")
                    continue
                }

                participantes.add(nombre)
                puntos.add(mutableListOf())
                println("Participante registrado con éxito.")

            }
            2 -> {
                if (participantes.isEmpty()) {
                    println("No hay participantes registrados.")
                    continue
                }

                println("==== Registrar puntos ====")
                println("Participantes Registrados:")
                for (participante in participantes) {
                    println(" - $participante")
                }

                println("Ingrese nombre del participante: ")
                val nombre = readln().trim()
                val index = existeParticipante(nombre, participantes)

                if (index == -1) {
                    println("Error: El participante ingresado no existe.")
                    continue
                }

                println("Ingrese los puntos a añadir: ")
                val puntosRegistrar = readln().toIntOrNull() ?: 0

                if (puntosRegistrar <= 0) {
                    println("Error: Los puntos deben ser mayores que cero.")
                    continue
                }

                puntos[index].add(puntosRegistrar)
                println("Puntos registrados correctamente.")
            }
            3 -> {
                if (participantes.isEmpty()) {
                    println("No hay participantes registrados.")
                    continue
                }

                println("==== Consultar Participante ====")
                println("Ingrese el nombre a consultar: ")
                val nombre = readln().trim()
                val index = existeParticipante(nombre, participantes)

                if (index == -1) {
                    println("Error: El participante no existe.")
                    continue
                }

                val totalPuntos = puntos[index].sum()
                val categoria = obtenerCategoria(totalPuntos)

                println("\n--- Información del Participante ---")
                println("Nombre: ${participantes[index]}")
                println("Total de puntos acumulados: $totalPuntos")
                println("Categoría: $categoria")
            }
            4 -> {
                if (participantes.isEmpty()) {
                    println("No hay datos suficientes para mostrar estadísticas.")
                    continue
                }

                println("==== Estadísticas del Torneo ====")
                val totalParticipantes = participantes.size
                var totalPuntosTorneo = 0
                var maxPuntos = Int.MIN_VALUE
                var minPuntos = Int.MAX_VALUE
                var nombreMax = ""
                var nombreMin = ""
                var countLeyenda = 0
                var countExperto = 0
                var countCompetidor = 0
                var countNovato = 0

                for (i in participantes.indices) {
                    val ptsAcumulados = puntos[i].sum()
                    totalPuntosTorneo += ptsAcumulados

                    if (ptsAcumulados > maxPuntos) {
                        maxPuntos = ptsAcumulados
                        nombreMax = participantes[i]
                    }
                    if (ptsAcumulados < minPuntos) {
                        minPuntos = ptsAcumulados
                        nombreMin = participantes[i]
                    }

                    when (obtenerCategoria(ptsAcumulados)) {
                        "Leyenda" -> countLeyenda++
                        "Experto" -> countExperto++
                        "Competidor" -> countCompetidor++
                        "Novato" -> countNovato++
                    }
                }

                val promedio = totalPuntosTorneo.toDouble() / totalParticipantes

                println("Cantidad total de participantes: $totalParticipantes")
                println("Total de puntos acumulados en el torneo: $totalPuntosTorneo")
                println("Promedio de puntos por participante: %.2f".format(promedio))
                println("Participante con mayor cantidad de puntos: $nombreMax ($maxPuntos pts)")
                println("Participante con menor cantidad de puntos: $nombreMin ($minPuntos pts)")
                println("\nDistribución por Categorías:")
                println(" - Leyenda: $countLeyenda")
                println(" - Experto: $countExperto")
                println(" - Competidor: $countCompetidor")
                println(" - Novato: $countNovato")
            }
            5 -> {
                println("Finalizando el programa del torneo. ¡Hasta luego!")
            }
            6 -> {
                if (participantes.isEmpty()) {
                    println("No hay participantes registrados.")
                    continue
                }
                val totalPuntosTorneo = puntos.sumOf { it.sum() }
                val promedio = totalPuntosTorneo.toDouble() / participantes.size

                println("==== Participantes Destacados (Puntuación > Promedio: %.2f) ====".format(promedio))
                var huboDestacados = false

                for (i in participantes.indices) {
                    val pts = puntos[i].sum()
                    if (pts > promedio) {
                        println(" - ${participantes[i]}: $pts pts (${obtenerCategoria(pts)})")
                        huboDestacados = true
                    }
                }
                if (!huboDestacados) {
                    println("Ningún participante supera el promedio actual.")
                }
            }
            else -> {
                println("Opción inválida. Intente de nuevo.")
            }
        }
    }
}