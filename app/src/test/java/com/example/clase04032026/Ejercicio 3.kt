package com.example.clase04032026

fun main() {
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("The movie ticket price for a person aged $child is \$${ticketPrice(child, isMonday)}.")
    println("The movie ticket price for a person aged $adult is \$${ticketPrice(adult, isMonday)}.")
    println("The movie ticket price for a person aged $senior is \$${ticketPrice(senior, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {
    return when {
        // Niños: 12 años o menos
        age in 0..12 -> 15

        // Adultos: 13 a 60 años
        age in 13..60 -> if (isMonday) 25 else 30

        // Adultos mayores: 61 a 100 años
        age in 61..100 -> 20

        // Fuera de rango
        else -> -1
    }
}