package com.example.androidmaster.sintaxis

fun main() {
    val weekDays = arrayOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo")

    println(weekDays[0])
    println(weekDays.size)


// Bubles para recorrer arrays

    for (position in weekDays.indices) {
        println(weekDays[position])
    }

    for ((position, value) in weekDays.withIndex()) {
        println("La posición $position, contiene $value")
    }
 for (day in weekDays) {
        println(day)
    }

}