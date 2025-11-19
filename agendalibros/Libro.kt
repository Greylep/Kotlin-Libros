package com.example.agendalibros;

import java.io.Serializable

// Lo hacemos serializable para poder usar el objeto en los activity

data class Libro(
    val id: Int, // Añadimos ID para SQLite (UD08)
    val titulo: String,
    val autor: String,
    val anioPublicacion: Int,
    val genero: String,
    val isbn: String,
    val sinopsis: String,
    val imagenResId: Int
): Serializable