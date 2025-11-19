package com.example.agendalibros

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.agendalibros.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LibroAdapter
    private lateinit var layoutManager: RecyclerView.LayoutManager
    private lateinit var miDAO: LibroDAO
    private lateinit var edicionLauncher: ActivityResultLauncher<Intent>

    private lateinit var listaLibros: MutableList<Libro>
    private lateinit var listaCompleta: MutableList<Libro>
    private var listaVacia = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        miDAO = LibroDAO()

        setupEdicionLauncher()
        initData()
        initRecyclerView()

        setupSearchView()
        setupSwipeRefresh()

        binding.rvLibros.setHasFixedSize(true)
        registerForContextMenu(binding.rvLibros)
    }

    private fun initData() {
        listaLibros = miDAO.cargarLista(context = this).toMutableList()
        listaCompleta = listaLibros.toMutableList()
        listaVacia = listaLibros.isEmpty()
    }

    private fun initRecyclerView() {
        layoutManager = LinearLayoutManager(this)
        binding.rvLibros.layoutManager = layoutManager
        adapter = LibroAdapter(listaLibros) { libro -> onItemSelected(libro) }
        binding.rvLibros.adapter = adapter
    }

    private fun setupEdicionLauncher() {
        edicionLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data

                @Suppress("DEPRECATION")
                val libroModificado = data?.getSerializableExtra("libro_modificado") as Libro?

                if (libroModificado != null) {
                    miDAO.actualizarLibro(this, libroModificado)

                    // Actualizar en ambas listas usando indexOfFirst en cada una
                    val indexLista = listaLibros.indexOfFirst { it.id == libroModificado.id }
                    val indexCompleta = listaCompleta.indexOfFirst { it.id == libroModificado.id }

                    if (indexLista != -1) {
                        listaLibros[indexLista] = libroModificado
                        adapter.notifyItemChanged(indexLista)
                    }

                    if (indexCompleta != -1) {
                        listaCompleta[indexCompleta] = libroModificado
                    }

                    Toast.makeText(this, "${libroModificado.titulo} actualizado.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Edición cancelada.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // MANEJO DE EVENTOS

    private fun onItemSelected(libro: Libro) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("libro", libro)
        startActivity(intent)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val position = item.groupId
        val libroAfectado: Libro = listaLibros[position]

        return when (item.itemId) {
            0 -> {
                mostrarDialogoEliminar(libroAfectado, position)
                true
            }
            1 -> {
                val intent = Intent(this, EdicionActivity::class.java)
                intent.putExtra("libro", libroAfectado)
                edicionLauncher.launch(intent)
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    private fun mostrarDialogoEliminar(libro: Libro, position: Int) {
        val alert = AlertDialog.Builder(this)
            .setTitle("Eliminar ${libro.titulo}")
            .setMessage("¿Estás seguro de que quieres eliminar ${libro.titulo}?")
            .setPositiveButton("Aceptar") { _, _ ->
                miDAO.eliminarLibro(this, libro)

                listaLibros.removeAt(position)
                listaCompleta.remove(libro)
                adapter.notifyItemRemoved(position)

                if (listaLibros.isEmpty()) {
                    listaVacia = true
                }

                Toast.makeText(this, "Se ha eliminado ${libro.titulo}", Toast.LENGTH_SHORT).show()
            }
            .setNeutralButton("Cerrar", null)
            .create()
        alert.show()
    }

    // BÚSQUEDA

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }
        })
    }

    private fun filterList(query: String?) {
        if (query.isNullOrEmpty()) {
            // Si no hay texto, mostrar toda la lista
            adapter.setFilteredList(listaCompleta)
        } else {
            // Filtrar por título o autor (case insensitive)
            val filteredList = listaCompleta.filter { libro ->
                libro.titulo.contains(query, ignoreCase = true) ||
                        libro.autor.contains(query, ignoreCase = true)
            }.toMutableList()

            adapter.setFilteredList(filteredList)

            if (filteredList.isEmpty()) {
                Toast.makeText(this, "No se encontraron resultados", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // SWIPE REFRESH

    private fun setupSwipeRefresh() {
        binding.srlDatos.setOnRefreshListener {
            // Solo recargar si la lista no está vacía
            if (!listaVacia) {
                recargarDatos()
            }
            binding.srlDatos.isRefreshing = false
        }
    }

    private fun recargarDatos() {
        listaLibros.clear()
        listaCompleta.clear()

        // Recargar desde la BD
        val librosRecargados = miDAO.cargarLista(this)
        listaLibros.addAll(librosRecargados)
        listaCompleta.addAll(librosRecargados)

        adapter.notifyDataSetChanged()

        Toast.makeText(this, "Lista recargada (${listaLibros.size} libros)", Toast.LENGTH_SHORT).show()
    }
}