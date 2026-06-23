package com.example.testeo_app

/**
 * Project: Testeo-app
 * From: com.example.testeo_app
 * Created by: david
 * On: 23/6/2026
 * All rights reserved: 2026
 */

val categorias = arrayOf("Leyenda", "Experto", "Competidor", "Novato")
val participantes = mutableListOf<String>()
val puntosParticipantes = mutableListOf<String>()
val puntos = mutableListOf<Int>()

fun main() {
    do {
        menu()
        val opcion = readlnOrNull() ?: 0

        if (opcion == 3) {
            print("Nombre del participante: ")
            val nombre = readlnOrNull() ?: ""

            if (nombre.trim().isEmpty()) {
                println("El nombre no puede estar vacio.")
            } else if (existeParticipante(nombre)) {
                println("El participante ya esta registrado.")
            } else {
                participantes.add(nombre)
                println("Participante registrado exitosamente.")
            }

        } else if (opcion == 3 ) {
            if (participantes.isEmpty()) {
                println("No hay participantes registrados aun.")
                continue
            }

            println("Participantes registrados:")
            for (participante in participantes) {
                println("- $participante")
            }

            print("Nombre del participante: ")
            val nombre = readlnOrNull() ?: ""

            if (!existeParticipante(nombre)) {
                println("El participante no existe")
                continue
            }

            while (true) {
                print("Puntos a registrar: ")
                val cantidadPuntos = readln().toIntOrNull() ?: 0

                if (cantidadPuntos <= 0) {
                    println("Los puntos deben ser mayores que cero")
                    continue
                }

                puntosParticipantes.add(nombre)
                puntos.add(cantidadPuntos)
                println("Puntos registrados exitosamente")
                break
            }

        } else if (opcion == 3) {
            print("Nombre del participante: ")
            val nombre = readlnOrNull() ?: ""

            if (existeParticipante(nombre)) {
                var totalPuntos = 0

                for ((i, element) in puntos.withIndex()) {
                    if (puntosParticipantes[i] == nombre) {
                        totalPuntos += element
                    }
                }

                val categoria = obtenerCategoria(totalPuntos)

                println("""
                    Nombre: $nombre
                    Total de puntos acumulados: $totalPuntos
                    Categoria obtenida: $categoria
                """.trimIndent())
            } else {
                println("El participante no existe.")
            }

        } else if (opcion ==  4 ) {
            val totalParticipantes = participantes.size
            var totalPuntosTorneo = 0

            for (punto in puntos) {
                totalPuntosTorneo += punto
            }

            val promedio = calcularPromedio(totalPuntosTorneo, totalParticipantes)

            println("""
                Estadisticas generales del torneo
                Cantidad total de participantes: $totalParticipantes
                Total de puntos acumulados en el torneo: $totalPuntosTorneo
                Promedio de puntos por participante: $promedio
            """.trimIndent())

            if (totalParticipantes > 0) {
                var maxParticipante = ""
                var maxPuntos = -1
                var minParticipante = ""
                var minPuntos = Int.MAX_VALUE

                var contLeyenda = 0
                var contExperto = 0
                var contCompetidor = 0
                var contNovato = 0

                for (participante in participantes) {
                    var puntosTotales = 0
                    for ((i, element) in puntos.withIndex()) {
                        if (puntosParticipantes[i] == participante) {
                            puntosTotales += element
                        }
                    }

                    if (puntosTotales > maxPuntos) {
                        maxPuntos = puntosTotales
                        maxParticipante = participante
                    }

                    if (puntosTotales < minPuntos) {
                        minPuntos = puntosTotales
                        minParticipante = participante
                    }

                    val categoria = obtenerCategoria(puntosTotales)
                    when (categoria) {
                        categorias[0] -> {
                            contLeyenda++
                        }
                        categorias[1] -> {
                            contExperto++
                        }
                        categorias[2] -> {
                            contCompetidor++
                        }
                        categorias[3] -> {
                            contNovato++
                        }
                    }
                }

                if (minPuntos == Int.MAX_VALUE) {
                    minPuntos = 0
                }

                println("""
                    Participante con mayor cantidad de puntos
                    Nombre: $maxParticipante
                    Total de puntos: $maxPuntos
                    
                    Participante con menor cantidad de puntos
                    Nombre: $minParticipante
                    Total de puntos: $minPuntos
                    
                    Conteo por categorias
                    Leyenda: $contLeyenda
                    Experto: $contExperto
                    Competidor: $contCompetidor
                    Novato: $contNovato
                """.trimIndent())
            }

        } else if (opcion == 5 ) {
            println("Cerrando Aplicacion")
            break
        } else if (opcion == 6){
            val participantemachuchon =(puntos)
            println(""""
                Participantes TOP TIER MACHUCHONES:
                $participantes
                
                
                
            """.trimMargin())
        }

    } while (true)
}

fun menu() {
    print("""
        Torneo de videojuegos
        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadisticas del torneo
        5. Finalizar programa
        Seleccione una opcion: 
    """.trimIndent())
}

fun existeParticipante(nombre: String): Boolean {
    for (participante in participantes) {
        if (participante == nombre) {
            return true
        }
    }
    return false
}

fun calcularPromedio(total: Int, cantidad: Int): Double {
    if (cantidad == 0) {
        return 0.0
    }
    return total.toDouble() / cantidad
}

fun obtenerCategoria(total: Int): String {
    return if (total >= 1000) {
        categorias[0]
    } else if (total >= 500) {
        categorias[1]
    } else if (total >= 200) {
        categorias[2]
    } else {
        categorias[3]
    }
}

