data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    var stock: Int
)

sealed class OpInventario {
    data class Exito(val mensaje: String) : OpInventario()
    data class Error(val mensaje: String) : OpInventario()
    object SinStock : OpInventario()
}

val inventario = mutableListOf<Producto>()

fun agregarProducto(producto: Producto): OpInventario {
    return if (inventario.any { it.id == producto.id }) {
        OpInventario.Error("Ya existe un producto con ese ID")
    } else {
        inventario.add(producto)
        OpInventario.Exito("Producto agregado correctamente")
    }
}

fun buscarPorId(id: Int): Producto? {
    return inventario.find { it.id == id }
}

fun actualizarStock(id: Int, nuevoStock: Int): OpInventario {
    val producto = buscarPorId(id)

    return when {
        producto == null -> OpInventario.Error("Producto no encontrado")
        nuevoStock < 0 -> OpInventario.Error("El stock no puede ser negativo")
        nuevoStock == 0 -> {
            producto.stock = 0
            OpInventario.SinStock
        }
        else -> {
            producto.stock = nuevoStock
            OpInventario.Exito("Stock actualizado correctamente")
        }
    }
}

fun eliminarProducto(id: Int): OpInventario {
    val producto = buscarPorId(id)

    return if (producto == null) {
        OpInventario.Error("Producto no encontrado")
    } else {
        inventario.remove(producto)
        OpInventario.Exito("Producto eliminado correctamente")
    }
}

fun listarDisponibles(): List<Producto> {
    return inventario.filter { it.stock > 0 }
}

fun List<Producto>.valorTotal(): Double {
    return this.sumOf { it.precio * it.stock }
}

fun List<Producto>.buscarPorNombre(query: String): List<Producto> {
    return this.filter { it.nombre.contains(query, ignoreCase = true) }
}

fun mostrarProducto(producto: Producto) {
    println("ID: ${producto.id} | Nombre: ${producto.nombre} | Precio: ${String.format("%.2f", producto.precio)} | Stock: ${producto.stock}")
}

fun mostrarResultado(resultado: OpInventario) {
    when (resultado) {
        is OpInventario.Exito -> println(resultado.mensaje)
        is OpInventario.Error -> println(resultado.mensaje)
        OpInventario.SinStock -> println("Producto sin stock")
    }
}

fun main() {
    while (true) {
        println("\n===== MENÚ INVENTARIO =====")
        println("1. Agregar producto")
        println("2. Listar todos los productos")
        println("3. Buscar producto por ID")
        println("4. Actualizar stock")
        println("5. Eliminar producto")
        println("6. Listar productos disponibles")
        println("7. Buscar producto por nombre")
        println("8. Mostrar valor total del inventario")
        println("0. Salir")
        print("Seleccione una opción: ")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Ingrese ID: ")
                val id = readLine()?.toIntOrNull()

                print("Ingrese nombre: ")
                val nombre = readLine()

                print("Ingrese precio: ")
                val precio = readLine()?.toDoubleOrNull()

                print("Ingrese stock: ")
                val stock = readLine()?.toIntOrNull()

                if (id == null || nombre.isNullOrBlank() || precio == null || stock == null) {
                    println("Datos inválidos")
                } else {
                    val resultado = agregarProducto(Producto(id, nombre, precio, stock))
                    mostrarResultado(resultado)
                }
            }

            2 -> {
                if (inventario.isEmpty()) {
                    println("No hay productos en el inventario")
                } else {
                    println("\n--- Lista de productos ---")
                    inventario.forEach { mostrarProducto(it) }
                }
            }

            3 -> {
                print("Ingrese el ID del producto: ")
                val id = readLine()?.toIntOrNull()

                if (id == null) {
                    println("ID inválido")
                } else {
                    val producto = buscarPorId(id)
                    if (producto != null) {
                        mostrarProducto(producto)
                    } else {
                        println("Producto no encontrado")
                    }
                }
            }

            4 -> {
                print("Ingrese el ID del producto: ")
                val id = readLine()?.toIntOrNull()

                print("Ingrese el nuevo stock: ")
                val nuevoStock = readLine()?.toIntOrNull()

                if (id == null || nuevoStock == null) {
                    println("Datos inválidos")
                } else {
                    val resultado = actualizarStock(id, nuevoStock)
                    mostrarResultado(resultado)
                }
            }

            5 -> {
                print("Ingrese el ID del producto a eliminar: ")
                val id = readLine()?.toIntOrNull()

                if (id == null) {
                    println("ID inválido")
                } else {
                    val resultado = eliminarProducto(id)
                    mostrarResultado(resultado)
                }
            }

            6 -> {
                val disponibles = listarDisponibles()

                if (disponibles.isEmpty()) {
                    println("No hay productos disponibles")
                } else {
                    println("\n--- Productos disponibles ---")
                    disponibles.forEach { mostrarProducto(it) }
                }
            }

            7 -> {
                print("Ingrese el nombre o parte del nombre: ")
                val query = readLine()

                if (query.isNullOrBlank()) {
                    println("Búsqueda inválida")
                } else {
                    val resultados = inventario.buscarPorNombre(query)

                    if (resultados.isEmpty()) {
                        println("No se encontraron productos")
                    } else {
                        println("\n--- Resultados de búsqueda ---")
                        resultados.forEach { mostrarProducto(it) }
                    }
                }
            }

            8 -> {
                val total = inventario.valorTotal()
                println("Valor total del inventario: ${String.format("%.2f", total)}")
            }

            0 -> {
                println("Saliendo del sistema...")
                break
            }

            else -> println("Opción inválida")
        }
    }
}