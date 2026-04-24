package com.example.catalogodefrutas

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configuración de las 14 frutas
        configurarBoton(R.id.btnManzanas, "Manzanas", "Crujientes, versátiles y el snack saludable por excelencia.", R.drawable.manzanas)
        configurarBoton(R.id.btnBananas, "Bananas", "El aliado perfecto para tus músculos y un impulso de vitalidad.", R.drawable.bananas)
        configurarBoton(R.id.btnCerezas, "Cerezas", "Delicados tesoros rojos que conquistan con su dulzura natural.", R.drawable.cerezas)
        configurarBoton(R.id.btnFrambuesas, "Frambuesas", "Pequeñas joyas del bosque con un equilibrio ácido y dulce ideal.", R.drawable.frambuesas)
        configurarBoton(R.id.btnFresas, "Fresas", "La esencia del romance y la frescura en una fruta irresistible.", R.drawable.fresas)
        configurarBoton(R.id.btnKiwis, "Kiwis", "Una explosión verde de vitalidad y bienestar para tu día.", R.drawable.kiwis)
        configurarBoton(R.id.btnMangos, "Mangos", "Carne suave y aroma tropical que transporta al paraíso.", R.drawable.mangos)
        configurarBoton(R.id.btnMelon, "Melón", "Pura suavidad y dulzor sutil para hidratar tu paladar.", R.drawable.melon)
        configurarBoton(R.id.btnNaranjas, "Naranjas", "Un rayo de sol líquido cargado de defensas naturales.", R.drawable.naranjas)
        configurarBoton(R.id.btnPera, "Pera", "Elegancia frutal con una jugosidad refrescante en cada mordida.", R.drawable.pera)
        configurarBoton(R.id.btnPina, "Piña", "Exotismo dorado que aporta un toque vibrante a tu dieta.", R.drawable.pina)
        configurarBoton(R.id.btnSandia, "Sandía", "La reina de la hidratación, dulce y ligera como ninguna otra.", R.drawable.sandia)
        configurarBoton(R.id.btnUvas, "Uvas", "Esferas de sabor listas para disfrutar en cualquier momento.", R.drawable.uvas)
        configurarBoton(R.id.btnZarzamora, "Zarzamora", "Poder antioxidante oculto tras un intenso color purpúreo.", R.drawable.zarzamora)
    }

    private fun configurarBoton(id: Int, nombre: String, descripcion: String, imagen: Int) {
        findViewById<ImageButton>(id).setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("FRUTA_NOMBRE", nombre)
            intent.putExtra("FRUTA_DESC", descripcion)
            intent.putExtra("FRUTA_IMG", imagen)
            startActivity(intent)
        }
    }
}