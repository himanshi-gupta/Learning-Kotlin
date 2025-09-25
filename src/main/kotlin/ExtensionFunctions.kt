package org.example

fun main(){
    val list1 = listOf(-8,9,12,89,94,76)
    val list2 = listOf(-8,90,12,89,94,76,90)
    val list3 = listOf(-8)
    val list4 = listOf<Int>()
    val list5 = listOf(-8,-12,-8,-16,-20)
    println("Sec largest in $list1 -> ${list1.secondLargest() ?: "Doesn't exist"}")
    println("Sec largest in $list2 -> ${list2.secondLargest() ?: "Doesn't exist"}")
    println("Sec largest in $list3 -> ${list3.secondLargest() ?: "Doesn't exist"}")
    println("Sec largest in $list4 -> ${list4.secondLargest() ?: "Doesn't exist"}")
    println("Sec largest in $list5 -> ${list5.secondLargest() ?: "Doesn't exist"}")
}

fun List<Int>.secondLargest(): Int?{
    if(this.isEmpty() || this.size<2)
        return null
    var largest = Int.MIN_VALUE
    var secLargest = Int.MIN_VALUE
    for(num in this){
        if(num>largest){
            secLargest = largest
            largest = num
        }
        else if(num>secLargest){
            secLargest = num
        }
    }
    return secLargest
}