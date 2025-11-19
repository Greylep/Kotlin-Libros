package com.example.agendalibros

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.util.Log
import com.example.agendalibros.LibroContract.Entrada.Companion as Entrada

class LibroDAO {

    // Lee todos los libros de SQLite
    fun cargarLista(context: Context?): MutableList<Libro> {
        val listaLibros = mutableListOf<Libro>()
        var cursor: Cursor? = null

        try {
            val db = DBOpenHelper.getInstance(context)!!.readableDatabase

            // Consulta SQL para obtener todos los libros
            val query = "SELECT * FROM ${Entrada.TABLA}"
            cursor = db.rawQuery(query, null)

            // Recorrer el cursor y crear objetos Libro
            if (cursor.moveToFirst()) {
                do {
                    val libro = Libro(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow(Entrada.IDCOL)),
                        titulo = cursor.getString(cursor.getColumnIndexOrThrow(Entrada.TITULO_COL)),
                        autor = cursor.getString(cursor.getColumnIndexOrThrow(Entrada.AUTOR_COL)),
                        anioPublicacion = cursor.getInt(cursor.getColumnIndexOrThrow(Entrada.ANIO_COL)),
                        genero = cursor.getString(cursor.getColumnIndexOrThrow(Entrada.GENERO_COL)),
                        isbn = cursor.getString(cursor.getColumnIndexOrThrow(Entrada.ISBN_COL)),
                        sinopsis = cursor.getString(cursor.getColumnIndexOrThrow(Entrada.SINOPSIS_COL)),
                        imagenResId = cursor.getInt(cursor.getColumnIndexOrThrow(Entrada.IMAGEN_COL))
                    )
                    listaLibros.add(libro)
                } while (cursor.moveToNext())
            }

            db.close()

        } catch (e: Exception) {
            Log.e("LibroDAO", "Error al cargar lista: ${e.message}")
            e.printStackTrace()
        } finally {
            cursor?.close()
        }

        return listaLibros
    }

    // Inserta un nuevo libro
    fun insertarLibro(context: Context?, libro: Libro) {
        val db = DBOpenHelper.getInstance(context)!!.writableDatabase
        db.execSQL(
            "INSERT INTO ${Entrada.TABLA} (${Entrada.TITULO_COL}, ${Entrada.AUTOR_COL}, ${Entrada.ANIO_COL}, ${Entrada.GENERO_COL}, ${Entrada.ISBN_COL}, ${Entrada.SINOPSIS_COL}, ${Entrada.IMAGEN_COL}) " +
                    "VALUES ('${libro.titulo}', '${libro.autor}', ${libro.anioPublicacion}, '${libro.genero}', '${libro.isbn}', '${libro.sinopsis}', ${libro.imagenResId});"
        )
        db.close()
    }

    // Actualiza un libro existente
    fun actualizarLibro(context: Context?, libro: Libro) {
        val db = DBOpenHelper.getInstance(context)!!.writableDatabase

        val values = ContentValues().apply {
            put(Entrada.TITULO_COL, libro.titulo)
            put(Entrada.AUTOR_COL, libro.autor)
            put(Entrada.ANIO_COL, libro.anioPublicacion)
            put(Entrada.GENERO_COL, libro.genero)
            put(Entrada.ISBN_COL, libro.isbn)
            put(Entrada.SINOPSIS_COL, libro.sinopsis)
            put(Entrada.IMAGEN_COL, libro.imagenResId)
        }

        val whereClause = "${Entrada.IDCOL} = ?"
        val whereArgs = arrayOf(libro.id.toString())

        db.update(Entrada.TABLA, values, whereClause, whereArgs)
        db.close()
    }

    // Elimina un libro por ID
    fun eliminarLibro(context: Context?, libro: Libro) {
        val db = DBOpenHelper.getInstance(context)!!.writableDatabase
        db.execSQL("DELETE FROM ${Entrada.TABLA} WHERE ${Entrada.IDCOL} = ${libro.id};")
        db.close()
    }
}