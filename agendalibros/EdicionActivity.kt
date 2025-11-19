package com.example.agendalibros

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import com.example.agendalibros.databinding.ActivityEdicionBinding
import android.app.Activity
import android.widget.Toast

class EdicionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEdicionBinding
    private var libroOriginal: Libro? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Asume que tienes activity_edicion.xml para el binding
        binding = ActivityEdicionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Recibir el libro a editar (corregido para API < 33)
        @Suppress("DEPRECATION")
        libroOriginal = intent.getSerializableExtra("libro") as Libro?

        if (libroOriginal != null) {
            // Rellenar formulario con datos del libro
            binding.etTitulo.setText(libroOriginal!!.titulo)
            binding.etAutor.setText(libroOriginal!!.autor)
            binding.etAnio.setText(libroOriginal!!.anioPublicacion.toString())
        }

        // Botón Cancelar: Cierra la Activity sin devolver resultados
        binding.btnCancelar.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }

        // Botón Guardar: Recoge los datos y los devuelve
        binding.btnGuardar.setOnClickListener {
            guardarYDevolverResultado()
        }
    }

    private fun guardarYDevolverResultado() {
        val nuevoTitulo = binding.etTitulo.text.toString()
        val nuevoAutor = binding.etAutor.text.toString()
        val nuevoAnio = binding.etAnio.text.toString().toIntOrNull()

        if (nuevoTitulo.isEmpty() || nuevoAutor.isEmpty() || nuevoAnio == null) {
            Toast.makeText(this, "Completa Título, Autor y Año.", Toast.LENGTH_SHORT).show()
            return
        }

        // Crea el objeto con los datos editados (copiando los demás campos)
        val libroModificado = libroOriginal!!.copy(
            titulo = nuevoTitulo,
            autor = nuevoAutor,
            anioPublicacion = nuevoAnio!!
        )

        // Prepara el Intent de respuesta y lo adjunta
        val resultadoIntent = Intent().apply {
            putExtra("libro_modificado", libroModificado)
        }

        setResult(Activity.RESULT_OK, resultadoIntent)
        finish() // Cierra la Activity
    }
}