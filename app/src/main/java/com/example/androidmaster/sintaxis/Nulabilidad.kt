package com.example.androidmaster.sintaxis

fun main() {

    "Javier"
    var lastName: String? = null // puede ser nulo

    println(lastName?.get(3) ?: "Esta nulo") // operador Elvis
}