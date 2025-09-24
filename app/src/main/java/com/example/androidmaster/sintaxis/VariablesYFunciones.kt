package com.example.androidmaster.sintaxis

//varibles

fun main() {
    showMyName()
    showMyAge(29)
    add(25, 76)
    val mySubtract = subtract(10, 5)
    println(mySubtract)
}

fun showMyName() {
    println("Me llamo Javier")
}

fun showMyAge(currentAge: Int) {
    println("Tengo $currentAge años")
}

fun add(firstNumber: Int, secondNumber: Int) {
    println("La suma es: ${firstNumber + secondNumber}")
}

fun subtract(firstNumber: Int, secondNumber: Int): Int {
    return firstNumber - secondNumber
    //despues de un return no puede haber mas codigo
}
fun subtractCool(firstNumber: Int, secondNumber: Int) = firstNumber-secondNumber

fun variablesAlfanumericas() {
    //VARIABLES ALFANUMERICAS
    //Char 'a' to 'z' or 'A' to 'Z'
    val name: Char = 'e'
    //String cadena de caracteres
    "Smith"
    println("My name is: $name")
}

fun variablesBooleanas() {
    //Boolean true or false
}

fun variablesNumericas() {
    //VARIABLES NUMERICAS
    val age: Int = 30
    var age2: Int = 32
    //Long -922,337,203,685,477,5808 to 9,223,372,036,854,775,807
    //Float -3.4028235E38 to 3.4028235E38   hay que poner f al final
    //Double -1.7976931348623157E308 to 1.7976931348623157E308
    println("sumas")
    println(age + age2)
    println("restas")
    println(age - age2)
    println("multriplicacion")
    println(age * age2)
    println("division")
    println(age / age2)
    println("modulo")
    println(age % age2)
}
