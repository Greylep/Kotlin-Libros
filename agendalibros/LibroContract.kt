package com.example.agendalibros

import android.provider.BaseColumns

class LibroContract {

    // Contenedor de constantes para la Base de Datos
    companion object {
        const val NOMBRE_BD = "dbLibros" // Nombre del archivo de la BD
        const val VERSION = 1           // Versión BD
    }

    // Contenedor de constantes para la tabla de libros
    // BaseColumns para ID
    class Entrada : BaseColumns {
        companion object {
            const val TABLA = "libros"
            // Nombres de las columnas según la clase Libro
            const val IDCOL = "id"
            const val TITULO_COL = "titulo"
            const val AUTOR_COL = "autor"
            const val ANIO_COL = "anio_publicacion"
            const val GENERO_COL = "genero"
            const val ISBN_COL = "isbn"
            const val SINOPSIS_COL = "sinopsis"
            const val IMAGEN_COL = "imagen"
        }
    }
}