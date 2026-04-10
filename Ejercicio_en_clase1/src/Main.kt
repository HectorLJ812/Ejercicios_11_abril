class producto(

    val nombre_producto: String,
    val precio_producto: Double,
    var cantidad: Int,
    val cantidad_minima: Int
){

    fun Stock_critico(): Boolean {
        return cantidad <= cantidad_minima
    }

    fun calcular_valor_Total(): Double {

        return precio_producto * cantidad
    }

    fun abastecer(unidades: Int){

        if (unidades > 0){

            cantidad += unidades
        }
    }
    fun vender(unidades: Int): Boolean {
        return if (unidades > 0 && cantidad >= unidades){
            cantidad -= unidades
            println("Se vendieron $unidades unidades de $nombre_producto. Stock actual: $cantidad")
            true
        } else {
            println("No se pudo vender $unidades unidades de $nombre_producto. Stock insuficiente...")
            false
        }
    }
}

class Inventario{
    private val productos = mutableListOf<producto>()
    fun agregar_producto(producto: producto) {
        productos.add(producto)
    }

    fun productos_en_alerta(): List<producto>{
        return productos.filter{it.Stock_critico()}
    }

    fun valor_total_inventario(): Double {

        return productos.sumOf { it.calcular_valor_Total() }
    }

    fun reportar(){
        println("Reporte de inventario")

        for(producto in productos){

            println("Producto: ${producto.nombre_producto}")
            println("Precio: ${producto.precio_producto}")
            println("Cantidad: ${producto.cantidad}")
            println("Cantidad minima: ${producto.cantidad_minima}")
            println("Valor Total: ${producto.calcular_valor_Total()}")
            println("Stock Critico: ${if (producto.Stock_critico())"Si" else "No"}")
            println("--------------------------------")
        }
        println("Valor total del inventario: Q${valor_total_inventario()}")

        val alerta = productos_en_alerta()
        if (alerta.isNotEmpty()) {
            println("\nProductos en alerta de stock:")
            for (producto in alerta) {
                println("- ${producto.nombre_producto} (Cantidad: ${producto.cantidad})")
            }
        } else {
            println("\nNo hay productos en alerta de stock.")
        }
        println("---------------------------------------")
    }
}

fun main(){
    val producto1 = producto("Monitor", 5000.0, 8, 3)
    val producto2 = producto("Mouse_pad", 50.0, 4, 2)
    val producto3 = producto("USB", 100.0, 2, 2)

    val inventario = Inventario()

    inventario.agregar_producto(producto1)
    inventario.agregar_producto(producto2)
    inventario.agregar_producto(producto3)

    println("\n---  Acciones ---")
    producto1.vender(4)
    producto2.vender(3)
    producto3.abastecer(5)
    producto2.vender(3)
    producto1.abastecer(2)

    inventario.reportar()
}