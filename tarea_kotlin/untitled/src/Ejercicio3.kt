data class Estudiante(
    val nombre: String,
    val grado: String,
    val notas: List<Double>
) {
    val promedio: Double
        get() = notas.average()
}

fun main() {
    val estudiantes = listOf(
        Estudiante("Ana", "10mo", listOf(80.0, 75.0, 90.0)),
        Estudiante("Luis", "11vo", listOf(60.0, 65.0, 70.0)),
        Estudiante("María", "9no", listOf(95.0, 88.0, 92.0)),
        Estudiante("Carlos", "12vo", listOf(72.0, 78.0, 74.0)),
        Estudiante("Sofía", "10mo", listOf(85.0, 91.0, 87.0))
    )

    val aprobados = estudiantes.filter { it.promedio >= 70.0 }
    val ordenados = aprobados.sortedByDescending { it.promedio }

    println("Top 3 estudiantes:")
    ordenados.take(3).forEachIndexed { index, estudiante ->
        println("${index + 1}. ${estudiante.nombre} - Promedio: ${String.format("%.1f", estudiante.promedio)}")
    }
}