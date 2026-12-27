package com.example.yussefprojectecafeteria

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

object Carrito {

    private val productos = linkedMapOf<Producto, Int>()

    private val _lineas = MutableLiveData<List<LineaCarrito>>(emptyList())
    val lineas: LiveData<List<LineaCarrito>> = _lineas

    fun agregar(producto: Producto) {
        productos[producto] = (productos[producto] ?: 0) + 1
        publicar()
    }

    fun quitar(producto: Producto) {
        val cantidad = productos[producto] ?: return
        if (cantidad > 1) {
            productos[producto] = cantidad - 1
        } else {
            productos.remove(producto)
        }
        publicar()
    }

    fun total(): Double = productos.entries.sumOf { it.key.precio * it.value }

    fun vaciar() {
        productos.clear()
        publicar()
    }

    private fun publicar() {
        _lineas.value = productos.map { LineaCarrito(it.key, it.value) }
    }
}