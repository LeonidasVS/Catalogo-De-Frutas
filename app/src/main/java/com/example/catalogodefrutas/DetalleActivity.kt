package com.example.catalogodefrutas

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        // Referenciar componentes
        val imgFruta = findViewById<ImageView>(R.id.imgFrutaDetalle)
        val txtTitulo = findViewById<TextView>(R.id.txtTituloFruta)
        val txtDesc = findViewById<TextView>(R.id.txtDescripcionFruta)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        // Obtener datos del Intent
        val nombre = intent.getStringExtra("FRUTA_NOMBRE")
        val descripcion = intent.getStringExtra("FRUTA_DESC")
        val imagenResId = intent.getIntExtra("FRUTA_IMG", 0)

        // Asignar valores a la UI
        txtTitulo.text = nombre
        txtDesc.text = descripcion
        imgFruta.setImageResource(imagenResId)

        // Acción del botón Volver
        btnVolver.setOnClickListener {
            finish()
        }
    }
}