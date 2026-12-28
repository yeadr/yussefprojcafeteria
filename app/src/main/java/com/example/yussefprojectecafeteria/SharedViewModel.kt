package com.example.yussefprojectecafeteria

import androidx.lifecycle.LiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map

class SharedViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    val usuario: String? = savedStateHandle[MenuActivity.EXTRA_USUARIO]

    val lineas: LiveData<List<LineaCarrito>> = Carrito.lineas
    val total: LiveData<Double> = lineas.map { Carrito.total() }
    val hayProductos: LiveData<Boolean> = lineas.map { it.isNotEmpty() }

    fun agregar(producto: Producto) {
        Carrito.agregar(producto)
    }

    fun quitar(producto: Producto) {
        Carrito.quitar(producto)
    }

    fun vaciarCarrito() {
        Carrito.vaciar()
    }
}