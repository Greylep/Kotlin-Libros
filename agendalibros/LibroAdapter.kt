package com.example.agendalibros


// Archivo: LibroAdapter.kt

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.agendalibros.R
import com.example.agendalibros.Libro

class LibroAdapter(

    // Lista de datos iniciales
    private var librosLista: MutableList<Libro>,

    // Funcion lambda para manejar el evento click
    private val onClickListener: (Libro) -> Unit

) : RecyclerView.Adapter<LibroViewHolder>() {

    // Crear y devolver ViewHolder, inflar layout
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LibroViewHolder {

        // Usamos el layout de CardView creado
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_libro,
            parent,
            false
        )
        return LibroViewHolder(view)
    }

    // Devuelve el número total de ítems en la lista
    override fun getItemCount(): Int {
        return librosLista.size
    }

    // Viewholder para rellenar con datos la lista + llamar al método render
    override fun onBindViewHolder(holder: LibroViewHolder, position: Int) {
        val item = librosLista[position]
        holder.render(item, onClickListener)
    }

    // Función para actualizar el contenido de la lista
    fun setFilteredList(mList: MutableList<Libro>) {
        librosLista = mList

        // Le decimos al RecyclerView que la lista ha cambiado
        notifyDataSetChanged()

    }
}