package com.example.tiendavirtualapp

object Carrito {
    val listaCarrito = mutableListOf<Producto>()

    fun agregar(producto: Producto) {
        listaCarrito.add(producto)
    }

    fun obtenerProductos(): List<Producto> {
        return listaCarrito
    }

    fun limpiar() {
        listaCarrito.clear()
    }
}
