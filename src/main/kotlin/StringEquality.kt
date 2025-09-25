package org.example

fun checkEquality(str1: String, str2 : String){
    val str3 = str1
    val str4 = java.lang.String("Poshmark")
    val str5 = str4.intern()

    println("Double Equals Examples - ")
    //Double Equals checks for content equality
    println("Str1 == Str2  - ${str1==str2}") // t
    println("Str1 == Str3  - ${str1==str3}") // t
    println("Str1 == Str4  - ${str1==str4}") // t

    println("Triple Equals Examples - ")
    //Triple Equals checks for identity(same reference)
    println("Str1 === Str2  - ${str1===str2}") // t
    println("Str1 === Str3  - ${str1===str3}") // t
    println("Str1 === Str4  - ${str1===str4}") // f

    println("Using Intern - ")
    // Intern add string from heap to same pool
    println("Str1 === Str5  - ${str1===str5}") // t
}
fun main(){
    checkEquality("Poshmark","Poshmark")
}