package com.example.androidmaster.sintaxis

fun main() {

}

fun ifMultipleOR() {
    var pet = "cat"

    if (pet == "dog" || pet == "cat") {
        println("Es un gato o un perro")
    }


}

fun ifMultiple() {
    val age = 18
    var parentPermission = false
    var imHappy = true
    if (age >= 18 && parentPermission && imHappy) {
        println("Puedes entrar al concierto")
    }
}

fun ifInt() {
    val age = 18
    if (age >= 18) {
        println("Eres mayor de edad")
    } else {
        println("Eres menor de edad")
    }
}

fun ifBoolean() {
    var soyFeliz = true
    //sin nada == true
    // con ! == false
    if (soyFeliz) {
        println("Estoy feliz")
    }
}

fun ifAnidado() {
    val animal = "dog"
    if (animal == "cat") {
        println("It's a cat")
    } else if (animal == "dog") {
        println("It's a dog")
    } else if (animal == "cow") {
        println("It's a cow")
    } else {
        println("It's another animal")
    }
}

fun ifBasico() {
    val name = "Aris"
    if (name == "Pepe") {
        println("Oye, la variable name es ARIS")
    } else {
        println("Oye, la variable name no es ARIS")
    }
}