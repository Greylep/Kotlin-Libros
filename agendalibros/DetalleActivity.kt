package com.example.agendalibros

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.agendalibros.databinding.ActivityDetalleBinding
import com.squareup.picasso.Picasso

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperar el objeto Libro pasado en el Intent
        // Usamos la función deprecada y hacemos un CAST explícito a Libro

        @Suppress("DEPRECATION")
        val libro = intent.getSerializableExtra("libro") as Libro?

        // Comprobar si el objeto existe y cargar la interfaz
        if (libro != null) {
            cargarDetalles(libro)
        } else {
            // Manejar error o simplemente cerrar
            finish()
        }

        // Acción del botón Volver
        binding.btnVolver.setOnClickListener {
            finish()
        }
    }


    // Rellena todos los campos de la interfaz con los datos del objeto Libro.

    private fun cargarDetalles(libro: Libro) {
        // Cargar la imagen con Picasso
        Picasso.get()
            .load(libro.imagenResId)
            .resize(160, 240)
            .centerInside()
            .into(binding.ivPortadaDetalle)

        // Rellenar el resto de los campos de texto
        binding.tvTituloDetalle.text = libro.titulo
        binding.tvAutorDetalle.text = libro.autor
        binding.tvAnioDetalle.text = libro.anioPublicacion.toString()
        binding.tvGenero.text = libro.genero
        binding.tvISBN.text = libro.isbn
        binding.tvSinopsis.text = libro.sinopsis

        // Configuramos el título de la Activity para que muestre el título del libro
        title = libro.titulo
    }
}