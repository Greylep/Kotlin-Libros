package com.example.agendalibros

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log // Import para manejo de errores
import com.example.agendalibros.LibroContract.Companion.NOMBRE_BD
import com.example.agendalibros.LibroContract.Companion.VERSION
import com.example.agendalibros.LibroContract.Entrada.Companion as Entrada

// Clase principal del auxiliar de la base de datos (BD)
class DBOpenHelper private constructor(context: Context?) :
// Heredamos y pasamos las constantes al constructor de SQLiteOpenHelper
    SQLiteOpenHelper(context, NOMBRE_BD, null, VERSION) {

    // 1. Método para crear la BD y las tablas (se ejecuta solo la primera vez)
    override fun onCreate(sqLiteDatabase: SQLiteDatabase) {
        try {
            // Sentencia SQL para crear la tabla de libros.
            // 'integer primary key' permite que el ID se autoincremente.
            val createTableSql = "CREATE TABLE ${Entrada.TABLA} (" +
                    "${Entrada.IDCOL} integer primary key, " +
                    "${Entrada.TITULO_COL} NVARCHAR(50) NOT NULL, " +
                    "${Entrada.AUTOR_COL} NVARCHAR(50) NOT NULL, " +
                    "${Entrada.ANIO_COL} INT NOT NULL, " +
                    "${Entrada.GENERO_COL} NVARCHAR(50), " +
                    "${Entrada.ISBN_COL} NVARCHAR(20), " +
                    "${Entrada.SINOPSIS_COL} TEXT, " +
                    "${Entrada.IMAGEN_COL} INT NOT NULL);"

            sqLiteDatabase.execSQL(createTableSql)

            // Llama a la función para insertar los datos iniciales
            inicializarBBDD(sqLiteDatabase)
        } catch (e: Exception) {
            Log.e("DBOpenHelper", "Error al crear la BD: ${e.message}")
            e.printStackTrace()
        }
    }

    // 2. Método para actualizar la BD (si se cambia el número de VERSION)
    override fun onUpgrade(sqLiteDatabase: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Elimina la tabla existente y la recrea
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS ${Entrada.TABLA};")
        onCreate(sqLiteDatabase)
    }

    /**
     * Inserta la lista inicial de libros desde el LibroProvider.
     */
    private fun inicializarBBDD(db: SQLiteDatabase) {
        val lista = LibroProvider.cargarListaInicial()
        for (libro in lista) {
            // Sentencia INSERT. Asegúrate de que los valores String estén entre comillas simples.
            db.execSQL(
                "INSERT INTO ${Entrada.TABLA}(" +
                        "${Entrada.IDCOL}, ${Entrada.TITULO_COL}, ${Entrada.AUTOR_COL}, ${Entrada.ANIO_COL}, ${Entrada.GENERO_COL}, ${Entrada.ISBN_COL}, ${Entrada.SINOPSIS_COL}, ${Entrada.IMAGEN_COL})" +
                        "VALUES (" +
                        "${libro.id}, " +
                        "'${libro.titulo}', " +
                        "'${libro.autor}', " +
                        "${libro.anioPublicacion}, " +
                        "'${libro.genero}', " +
                        "'${libro.isbn}', " +
                        "'${libro.sinopsis}', " +
                        "${libro.imagenResId});"
            )
        }
    }

    // 3. Implementación del Patrón Singleton (solo una instancia del Helper)
    companion object {
        private var dbOpen: DBOpenHelper? = null

        fun getInstance(context: Context?): DBOpenHelper? {
            if (dbOpen == null) dbOpen = DBOpenHelper(context)
            return dbOpen
        }
    }
}