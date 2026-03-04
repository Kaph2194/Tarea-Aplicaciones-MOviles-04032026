package com.example.clase04032026

fun main() {
    // Creamos el objeto con los datos de Bob Marley
    // El álbum de estudio es de 1974, la versión "Live!" es de 1975
    val bobMarleySong = Song(
        title = "No Woman, No Cry",
        artist = "Bob Marley & The Wailers",
        yearPublished = 1974,
        playCount = 950000 // Un número alto para reflejar su éxito
    )

    // Llamamos al método que imprime la descripción
    bobMarleySong.printDescription()

    // Verificamos si es popular según nuestra lógica
    if (bobMarleySong.isPopular) {
        println("Estado: Esta cancion es un hit mundial.")
    } else {
        println("Estado: Esta canción aun es un tesoro escondido.")
    }
}

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    val playCount: Int
) {
    val isPopular: Boolean
        get() = playCount >= 1000

    fun printDescription() {
        println("'$title', interpretada por $artist, se lanzo en $yearPublished y se ha escuchado $playCount veces.")
    }
}