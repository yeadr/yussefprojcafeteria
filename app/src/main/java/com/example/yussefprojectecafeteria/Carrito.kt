package com.example.yussefprojectecafeteria

object Carrito {

    private val productos = linkedMapOf<Producto, Int>()

    fun agregar(producto: Producto) {
        productos[producto] = (productos[producto] ?: 0) + 1
    }

    fun quitar(producto: Producto) {
        val cantidad = productos[producto] ?: return
        if (cantidad > 1) {
            productos[producto] = cantidad - 1
        } else {
            productos.remove(producto)
        }
    }

    fun lineas(): List<LineaCarrito> = productos.map { LineaCarrito(it.key, it.value) }

    fun total(): Double = productos.entries.sumOf { it.key.precio * it.value }

    fun vaciar() {
        productos.clear()
    }
}