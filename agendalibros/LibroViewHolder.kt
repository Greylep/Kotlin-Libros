package com.example.agendalibros

import android.view.ContextMenu
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.agendalibros.databinding.ItemLibroBinding
import com.squareup.picasso.Picasso

class LibroViewHolder(view: View) : RecyclerView.ViewHolder(view), View.OnCreateContextMenuListener {

    private val binding = ItemLibroBinding.bind(view)

    fun render(libro: Libro, onClickListener: (Libro) -> Unit) {
        // Campos de texto
        binding.tvTitulo.text = libro.titulo
        binding.tvAutor.text = libro.autor
        binding.tvAnio.text = libro.anioPublicacion.toString()

        // Picasso para cargar la imagen
        Picasso.get()
            .load(libro.imagenResId)
            .resize(80, 120)
            .centerInside()
            .into(binding.ivPortada)

        // Click normal
        itemView.setOnClickListener {
            onClickListener(libro)
        }

        // Menú contextual (click largo)
        itemView.setOnCreateContextMenuListener(this)
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        menu?.setHeaderTitle("Opciones")
        menu?.add(this.adapterPosition, 0, 0, "Eliminar")
        menu?.add(this.adapterPosition, 1, 1, "Editar")
    }
}