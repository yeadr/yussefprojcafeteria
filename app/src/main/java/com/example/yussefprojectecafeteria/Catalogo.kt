package com.example.yussefprojectecafeteria

object Catalogo {

    val menjars = listOf(
        Producto("Bocadillo de jamón", 4.50),
        Producto("Bocadillo de tortilla", 4.00),
        Producto("Sándwich mixto", 3.50),
        Producto("Ensalada", 6.00),
        Producto("Hamburguesa", 7.50)
    )

    val begudes = listOf(
        Producto("Café solo", 1.30),
        Producto("Café con leche", 1.60),
        Producto("Té", 1.50),
        Producto("Zumo de naranja", 2.80),
        Producto("Agua", 1.20)
    )

    val postres = listOf(
        Producto("Croissant", 1.50),
        Producto("Tarta de queso", 3.80),
        Producto("Brownie", 3.20),
        Producto("Flan", 2.50),
        Producto("Helado", 2.90)
    )
}