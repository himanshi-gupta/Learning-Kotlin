package org.example

data class UserDataClass(
    var firstName: String,
    var lastName: String,
    val gender: Char,
    var email: String
)

class User(var email : String ){
    lateinit var firstName: String;
    lateinit var lastName: String;
    var gender: Char = 'F';
    constructor(firstName: String, lastName: String, gender: Char, email: String) : this(email){
        this.firstName = firstName
        this.lastName = lastName
        this.gender = gender
    }

    fun copy(firstName: String = this.firstName, lastName: String = this.lastName, gender: Char = this.gender, email: String = this.email) : User = User(firstName,lastName, gender, email)

    override fun toString() = "User(firstName=${firstName}, lastName=${lastName}, gender=${gender}, email=${email})"

}

fun main(){
    val user1 = UserDataClass("Himanshi","Gupta",'F',"abc@gmail.com")
    val user3 = UserDataClass("Himanshi","Gupta",'F',"abc@gmail.com")

    val user2 = User("Himanshi","Gupta",'F',"abc@gmail.com")
    val user4 = User("Himanshi","Gupta",'F',"abc@gmail.com")

    val user1Copy = user1
    val user2Copy = user2

    println("toString Examples - ")
    // Data Class - prints the class name with all properties
    println("User1 - ${user1.toString()}")
    // Normal Class - prints the class name with memory address by default or can be overrided
    println("User2 - ${user2.toString()}")

    println("\ncopy Examples - ")
    // Data Class - returns a new object with new properties
    println("User1 - ${user1.copy(email = "def@gmail.com")}")
    // Normal Class - Doesn't have copy method, can be created
    println("User2 - ${user2.copy(email = "dfe@gmail.com", firstName = "Ria")}")

    println("\nhashCode Examples - ")
    // Data Class - calculate based on properties
    println("User1 - ${user1.hashCode()}")
    println("User1Copy - ${user1Copy.hashCode()}") // Hashcode is same as properties are same
    println("User3 - ${user3.hashCode()}")     // Hashcode is same as properties are same

    // Normal class - calculate based on identity(reference)
    println("User2 - ${user2.hashCode()}")
    println("User2Copy - ${user2Copy.hashCode()}") // Hashcode is same as properties are same
    println("User4 - ${user4.hashCode()}")     // Hashcode is same as properties are same

    println("\nDouble Equal Examples - ")
    // Data Class - Structural Equality(same prop values)
    println("User1 == User3 - ${user1==user3}")
    println("User1 == User1Copy - ${user1==user1Copy}")
    // Normal Class - Identity(refering to same obj) can be overriden for desired behaviour
    println("User2 == User4 - ${user2==user4}")
    println("User2 == User2Copy - ${user2==user2Copy}")

    println("\nTriple Equal Examples - ")
    // Data Class - Identity(refering to same obj)
    println("User1 === User3 - ${user1===user3}")
    println("User1 === User1Copy - ${user1===user1Copy}")
    // Normal Class - Identity(refering to same obj)
    println("User2 === User4 - ${user2===user4}")
    println("User2 === User2Copy - ${user2===user2Copy}")
}
