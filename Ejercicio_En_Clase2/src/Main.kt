class Estudiante(
    val nombre: String,
    val notas: MutableList<Double> = mutableListOf()
) {

    fun promedio(): Double {
        return if (notas.isNotEmpty()) {
            notas.average()
        } else {
            0.0
        }
    }

    fun nota_mas_alta(): Double {
        return if (notas.isNotEmpty()) {
            notas.maxOrNull() ?: 0.0
        } else {
            0.0
        }
    }

    fun nota_mas_baja(): Double {
        return if (notas.isNotEmpty()) {
            notas.minOrNull() ?: 0.0
        } else {
            0.0
        }
    }

    fun obtener_nivel(): String {
        val promedio = promedio()
        return when {
            promedio >= 90 -> "Excelente"
            promedio >= 60 -> "Aprobado"
            else -> "Reprobado"
        }
    }

    fun agregar_nota(nota: Double) {
        if (nota in 0.0..100.0) {
            notas.add(nota)
        } else {
            println("La nota $nota no es valida para $nombre. Debe estar entre 0 y 100...")
        }
    }
}

class Curso(
    val nombre: String,
    val estudiantes: MutableList<Estudiante> = mutableListOf()
) {

    fun promedio_general(): Double {
        return if (estudiantes.isNotEmpty()) {
            estudiantes.map { it.promedio() }.average()
        } else {
            0.0
        }
    }

    fun estudiantes_aprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() >= 60 }
    }

    fun estudiantes_reprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() < 60 }
    }

    fun estudiante_estrella(): Estudiante {
        return estudiantes.maxByOrNull { it.promedio() }
            ?: Estudiante("Sin estudiantes")
    }

    fun generarReporte() {
        println("\n Reporte del curso")
        println("Curso: $nombre")
        println("Promedio general del curso: ${"%.2f".format(promedio_general())}")
        println("---------------------------------------")

        for (estudiante in estudiantes) {
            println("Estudiante: ${estudiante.nombre}")
            println("Notas: ${estudiante.notas}")
            println("Promedio: ${"%.2f".format(estudiante.promedio())}")
            println("Nota mas alta: ${estudiante.nota_mas_alta()}")
            println("Nota mas baja: ${estudiante.nota_mas_baja()}")
            println("Nivel: ${estudiante.obtener_nivel()}")
            println("---------------------------------------")
        }

        println("Estudiantes aprobados: ${estudiantes_aprobados().size}")
        for (aprobado in estudiantes_aprobados()) {
            println("- ${aprobado.nombre} (${ "%.2f".format(aprobado.promedio()) })")
        }

        println("\nEstudiantes reprobados: ${estudiantes_aprobados().size}")
        for (reprobado in estudiantes_reprobados()) {
            println("- ${reprobado.nombre} (${ "%.2f".format(reprobado.promedio()) })")
        }

        val mejor = estudiante_estrella()
        println("\nEstudiante estrella: ${mejor.nombre} con promedio ${"%.2f".format(mejor.promedio())}")
        println("---------------------------------")
    }
}

fun main() {
    val estudiante1 = Estudiante("Juan")
    estudiante1.agregar_nota(92.0)
    estudiante1.agregar_nota(85.0)
    estudiante1.agregar_nota(94.0)

    val estudiante2 = Estudiante("Pedro")
    estudiante2.agregar_nota(77.0)
    estudiante2.agregar_nota(63.0)
    estudiante2.agregar_nota(56.0)

    val estudiante3 = Estudiante("Federico")
    estudiante3.agregar_nota(45.0)
    estudiante3.agregar_nota(60.0)
    estudiante3.agregar_nota(54.0)

    val estudiante4 = Estudiante("Luisa")
    estudiante4.agregar_nota(100.0)
    estudiante4.agregar_nota(90.0)
    estudiante4.agregar_nota(95.0)

    val curso = Curso("Programacion")
    curso.estudiantes.add(estudiante1)
    curso.estudiantes.add(estudiante2)
    curso.estudiantes.add(estudiante3)
    curso.estudiantes.add(estudiante4)

    curso.generarReporte()
}
