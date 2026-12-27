package com.example.yussefprojectecafeteria

import androidx.lifecycle.ViewModel

abstract class ProductosViewModel : ViewModel() {

    abstract val productos: List<Producto>

    fun agregar(producto: Producto) {
        Carrito.agregar(producto)
    }
}