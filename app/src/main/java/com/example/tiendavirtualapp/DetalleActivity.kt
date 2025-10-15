package com.example.tiendavirtualapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val imgDetalle = findViewById<ImageView>(R.id.imgDetalle)
        val tvNombre = findViewById<TextView>(R.id.tvNombreDetalle)
        val tvPrecio = findViewById<TextView>(R.id.tvPrecioDetalle)
        val tvDescripcion = findViewById<TextView>(R.id.tvDescripcion)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)

        // Recibir datos
        val nombre = intent.getStringExtra("nombre")
        val precio = intent.getDoubleExtra("precio", 0.0)
        val imagen = intent.getIntExtra("imagen", R.mipmap.ic_launcher)

        // Mostrar datos
        tvNombre.text = nombre
        tvPrecio.text = "$${precio}"
        tvDescripcion.text = "Este excelente producto llamado $nombre, es ideal para tu uso diario."
        imgDetalle.setImageResource(imagen)

        // Acción al presionar el botón
        btnAgregar.setOnClickListener {
            val producto = Producto(nombre ?: "", precio, imagen)
            Carrito.agregar(producto)
            Toast.makeText(this, "$nombre agregado al carrito", Toast.LENGTH_SHORT).show()
        }
    }

}
