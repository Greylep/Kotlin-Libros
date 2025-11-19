package com.example.agendalibros


import com.example.agendalibros.R
import com.example.agendalibros.Libro

class LibroProvider {
    companion object {
        fun cargarListaInicial(): MutableList<Libro> {
            return mutableListOf(
                Libro(
                    id = 1, titulo = "1984",
                    autor = "George Orwell",
                    anioPublicacion = 1949,
                    genero = "Distopía",
                    isbn = "978-84-450-1277-2",
                    sinopsis = "La vida bajo un régimen de vigilancia constante.",
                    imagenResId = R.drawable.a1984
                ),
                Libro(
                    id = 2, titulo = "Cien años de soledad",
                    autor = "G. G. Márquez",
                    anioPublicacion = 1967,
                    genero = "Realismo mágico",
                    isbn = "978-84-9759-220-8",
                    sinopsis = "La saga de la familia Buendía en Macondo.",
                    imagenResId = R.drawable.cien_anhos_de_soledad
                ),
                Libro(
                    id = 3, titulo = "El Código Da Vinci",
                    autor = "Dan Brown",
                    anioPublicacion = 2003,
                    genero = "Misterio",
                    isbn = "978-84-0817-572-8",
                    sinopsis = "Un simbologista resuelve un misterio en París.",
                    imagenResId = R.drawable.codigo_da_vinci
                ),
                Libro(
                    id = 4, titulo = "Crónica del pájaro que da cuerda al mundo",
                    autor = "Haruki Murakami",
                    anioPublicacion = 1994,
                    genero = "Ficción",
                    isbn = "978-84-8310-171-1",
                    sinopsis = "Búsqueda de un gato y su esposa, con elementos surrealistas.",
                    imagenResId = R.drawable.cronica_del_pajaro
                ),
                Libro(
                    id = 5, titulo = "Crónica de una muerte anunciada",
                    autor = "G. G. Márquez",
                    anioPublicacion = 1981,
                    genero = "Novela",
                    isbn = "978-84-9759-243-7",
                    sinopsis = "Historia de un crimen anunciado y por qué nadie lo detuvo.",
                    imagenResId = R.drawable.cronica_muerte_anunciada
                ),

                Libro(
                    id = 6, titulo = "Cumbres Borrascosas",
                    autor = "Emily Brontë",
                    anioPublicacion = 1847,
                    genero = "Gótico",
                    isbn = "978-84-0818-180-4",
                    sinopsis = "Historia de la pasión destructiva entre Catherine y Heathcliff.",
                    imagenResId = R.drawable.cumbres_borrascosas
                ),
                Libro(
                    id = 7, titulo = "Don Quijote de la Mancha",
                    autor = "Miguel de Cervantes",
                    anioPublicacion = 1605,
                    genero = "Novela",
                    isbn = "978-84-2047-987-3",
                    sinopsis = "Las aventuras del hidalgo que pierde la cordura por leer libros de caballería.",
                    imagenResId = R.drawable.don_quijote_de_la_mancha
                ),
                Libro(
                    id = 8, titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    anioPublicacion = 1937,
                    genero = "Fantasía",
                    isbn = "978-84-450-0065-6",
                    sinopsis = "El viaje inesperado de Bilbo Bolsón.",
                    imagenResId = R.drawable.el_hobbit
                ),
                Libro(
                    id = 9, titulo = "El nombre del viento",
                    autor = "Patrick Rothfuss",
                    anioPublicacion = 2007,
                    genero = "Fantasía",
                    isbn = "978-84-9908-247-9",
                    sinopsis = "Un famoso héroe en retiro cuenta su historia.",
                    imagenResId = R.drawable.el_nombre_del_viento
                ),
                Libro(
                    id = 10, titulo = "El Principito",
                    autor = "Antoine de Saint-Exupéry",
                    anioPublicacion = 1943,
                    genero = "Cuento",
                    isbn = "978-84-16750-37-5",
                    sinopsis = "Un piloto se encuentra con un pequeño príncipe en el desierto.",
                    imagenResId = R.drawable.el_principito
                ),

                Libro(
                    id = 11, titulo = "Fahrenheit 451",
                    autor = "Ray Bradbury",
                    anioPublicacion = 1953,
                    genero = "Ciencia Ficción",
                    isbn = "978-84-9793-005-5",
                    sinopsis = "Un futuro distópico donde los bomberos queman libros.",
                    imagenResId = R.drawable.fahrenheit_451
                ),
                Libro(
                    id = 12, titulo = "El Gran Gatsby",
                    autor = "F. Scott Fitzgerald",
                    anioPublicacion = 1925,
                    genero = "Novela",
                    isbn = "978-84-0142-141-9",
                    sinopsis = "Un millonario y su amor no correspondido en los locos años 20.",
                    imagenResId = R.drawable.gran_gatsby
                ),
                Libro(
                    id = 13, titulo = "Harry Potter y la Piedra Filosofal",
                    autor = "J.K. Rowling",
                    anioPublicacion = 1997,
                    genero = "Fantasía",
                    isbn = "978-84-7888-445-2",
                    sinopsis = "Un joven mago descubre su herencia y va a Hogwarts.",
                    imagenResId = R.drawable.harry_potter
                ),
                Libro(
                    id = 14, titulo = "La ladrona de libros",
                    autor = "Markus Zusak",
                    anioPublicacion = 2005,
                    genero = "Ficción Histórica",
                    isbn = "978-84-9908-807-5",
                    sinopsis = "Contada por la Muerte, narra la vida de una niña en la Alemania nazi.",
                    imagenResId = R.drawable.la_ladrona_de_libros
                ),
                Libro(
                    id = 15, titulo = "La sombra del viento",
                    autor = "Carlos Ruiz Zafón",
                    anioPublicacion = 2001,
                    genero = "Misterio",
                    isbn = "978-84-0827-857-3",
                    sinopsis = "Un niño descubre un libro que le cambiará la vida.",
                    imagenResId = R.drawable.la_sombra_del_viento
                ),

                Libro(
                    id = 16, titulo = "Los Juegos del Hambre",
                    autor = "Suzanne Collins",
                    anioPublicacion = 2008,
                    genero = "Ciencia Ficción",
                    isbn = "978-84-2720-212-2",
                    sinopsis = "Jóvenes luchan a muerte en una arena televisada.",
                    imagenResId = R.drawable.los_juegos_del_hambre
                ),
                Libro(
                    id = 17, titulo = "Matar a un ruiseñor",
                    autor = "Harper Lee",
                    anioPublicacion = 1960,
                    genero = "Novela",
                    isbn = "978-84-9070-121-8",
                    sinopsis = "Una niña observa a su padre, un abogado, defender a un hombre negro.",
                    imagenResId = R.drawable.matar_ruisenor
                ),
                Libro(
                    id = 18, titulo = "Orgullo y prejuicio",
                    autor = "Jane Austen",
                    anioPublicacion = 1813,
                    genero = "Romance",
                    isbn = "978-84-8428-488-8",
                    sinopsis = "Las complejas relaciones sociales en la Inglaterra del siglo XIX.",
                    imagenResId = R.drawable.orgullo_y_prejuicio
                ),
                Libro(
                    id = 19, titulo = "Rebelión en la granja",
                    autor = "George Orwell",
                    anioPublicacion = 1945,
                    genero = "Sátira Política",
                    isbn = "978-84-1404-080-5",
                    sinopsis = "Animales expulsan a su dueño y crean una sociedad propia.",
                    imagenResId = R.drawable.rebelion_granja
                ),
                Libro(
                    id = 20, titulo = "Siddhartha",
                    autor = "Hermann Hesse",
                    anioPublicacion = 1922,
                    genero = "Filosofía",
                    isbn = "978-84-9989-985-5",
                    sinopsis = "Viaje espiritual de un joven indio en busca de la iluminación.",
                    imagenResId = R.drawable.siddhartha
                )
            )
        }
    }
}