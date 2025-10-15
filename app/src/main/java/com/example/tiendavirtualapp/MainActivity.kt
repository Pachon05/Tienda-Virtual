package com.example.tiendavirtualapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configurar RecyclerView
        val rvProductos = findViewById<RecyclerView>(R.id.rvProductos)
        rvProductos.layoutManager = LinearLayoutManager(this)

        // Configurar botón del carrito
        val btnVerCarrito = findViewById<Button>(R.id.btnVerCarrito)
        btnVerCarrito.setOnClickListener {
            val intent = Intent(this, CarritoActivity::class.java)
            startActivity(intent)
        }

        //  Lista de productos
        val listaProductos = listOf(
            Producto("Audífonos Bluetooth", 120000.0, R.drawable.audifonos),
            Producto("Mouse Gamer", 100000.0, R.drawable.mouse),
            Producto("Teclado Gamer", 150000.0, R.drawable.teclado),
            Producto("Monitor LED", 250000.0, R.drawable.monitor)
        )

        rvProductos.adapter = ProductoAdapter(listaProductos) { producto ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("nombre", producto.nombre)
            intent.putExtra("precio", producto.precio)
            intent.putExtra("imagen", producto.imagen)
            startActivity(intent)
        }
    }
}
