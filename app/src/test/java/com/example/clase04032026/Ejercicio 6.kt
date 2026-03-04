package com.example.clase04032026

fun main() {
    val amanda = Person("Amanda", 33, "jugar tenis", null)
    val atiqah = Person("Ana", 28, "escalar", amanda)

    amanda.showProfile()
    atiqah.showProfile()
}

class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {
    fun showProfile() {
        println("Nombre: $name")
        println("Edad: $age")

        // 1. Uso de .let para el hobby: solo imprime si no es nulo
        hobby?.let {
            print("Le gusta $it. ")
        }

        // 2. Uso de .let para el referente
        // Si existe el referente (referrer != null), entra al bloque
        referrer?.let {
            print("Tiene un referente llamado ${it.name}")

            // Verificamos si ese referente tiene un hobby propio
            it.hobby?.let { hobbyReferente ->
                print(", a quien le gusta $hobbyReferente.")
            } ?: print(".")

        } ?: print("No tiene un referente.") // Plan B si el referente es nulo

        // Salto de linea para separar los perfiles en la consola
        println("\n")
    }
}