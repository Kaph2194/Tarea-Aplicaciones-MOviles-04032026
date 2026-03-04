package com.example.clase04032026

fun main() {
    val myFoldablePhone = FoldablePhone()

    // Intento encenderlo mientras esta plegado (por defecto esta plegado)
    myFoldablePhone.switchOn()
    myFoldablePhone.checkPhoneScreenLight()

    // Lo despliego y trato de encenderlo de nuevo
    myFoldablePhone.unfold()
    myFoldablePhone.switchOn()
    myFoldablePhone.checkPhoneScreenLight()
}

// Marcamos la clase como 'open' para permitir la herencia
open class Phone(var isScreenLightOn: Boolean = false) {
    // Marcamos la funcion como 'open' para poder modificarla en la subclase
    open fun switchOn() {
        isScreenLightOn = true
    }

    fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}

// FoldablePhone hereda de Phone
class FoldablePhone(var isFolded: Boolean = true) : Phone() {

    // Cambiamos el comportamiento de switchOn
    override fun switchOn() {
        if (!isFolded) {
            isScreenLightOn = true
        } else {
            println("No se puede encender: el telefono esta plegado.")
        }
    }

    // Metodos para cambiar el estado de plegado
    fun fold() {
        isFolded = true
    }

    fun unfold() {
        isFolded = false
    }
}