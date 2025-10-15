package com.example.tiendavirtualapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CarritoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito)

        val rvCarrito = findViewById<RecyclerView>(R.id.rvCarrito)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        rvCarrito.layoutManager = LinearLayoutManager(this)
        val productosEnCarrito = Carrito.obtenerProductos()
        rvCarrito.adapter = ProductoAdapter(productosEnCarrito) {}

        // Total
        val total = productosEnCarrito.sumOf { it.precio }
        tvTotal.text = "Total: $${String.format("%.2f", total)}"

        btnFinalizar.setOnClickListener {
            if (productosEnCarrito.isNotEmpty()) {
                Carrito.limpiar()
                val intent = Intent(this, ConfirmacionActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
