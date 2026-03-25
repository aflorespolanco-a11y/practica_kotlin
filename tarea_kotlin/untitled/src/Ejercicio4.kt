data class Contacto(
    val nombre: String,
    val telefono: String?,
    val email: String?
)

fun buscarContacto(id: String, directorio: Map<String, Contacto?>): Contacto? {
    return directorio[id]
}

fun main() {
    val directorio: Map<String, Contacto?> = mapOf(
        "C1" to Contacto("Ana López", "5555-1111", "ana@gmail.com"),
        "C2" to Contacto("Luis Pérez", null, "luis@gmail.com"),
        "C3" to Contacto("María Gómez", "5555-3333", null),
        "C4" to null
    )

    val contacto = buscarContacto("C2", directorio)

    contacto?.let {
        println("Contacto encontrado: ${it.nombre}")
        println("Teléfono: ${it.telefono ?: "No disponible"}")
        println("Email: ${it.email ?: "No disponible"}")
    } ?: println("El contacto no existe")

    val otroContacto = buscarContacto("C4", directorio)
    println("Teléfono seguro: ${otroContacto?.telefono ?: "No disponible"}")
    println("Email seguro: ${otroContacto?.email ?: "No disponible"}")
}