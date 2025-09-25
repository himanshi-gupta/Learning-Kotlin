package org.example

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.supervisorScope

/*
Coroutine Structured Concurrency
- Simulate 3 API calls: fetchUser(), fetchPosts(), fetchComments().
- Implement a function to execute sequentially.
- Implement a function to execution parallely.
- Add exception handling so if one API fails, the others still return safely.
*/

suspend fun fetchUser() : String{
    delay(1000)
    println("In fetchUser fn")
//    throw RuntimeException("FetchUser Failed!")
    return "User"
}

suspend fun fetchPost() : String{
    delay(100)
    println("In fetchPost fn")
    throw RuntimeException("FetchPosts Failed!")
    return "UserPosts"

}

suspend fun fetchComments() : String{
    delay(10)
    println("In fetchComments fn")
//    throw RuntimeException("FetchComments Failed!")
    return "UserComments"
}

@OptIn(DelicateCoroutinesApi::class)
suspend fun parExecWithExp(handler : CoroutineExceptionHandler){
    supervisorScope {
        launch(handler) {
            val users = async { fetchUser() }
            println("Users after fetching: ${users.await()}")
        }
        launch(handler) {
            val posts = async { fetchPost() }
            println("Posts after fetching: ${posts.await()}")
        }
        launch(handler) {
            val comments = async { fetchComments() }
            println("Comments after fetching: ${comments.await()}")
        }
    }
}

suspend fun seqExecWithexp(){
    supervisorScope {
        val users = async { fetchUser() }
        try{
            println("Users after fetching: ${users.await()}")
        }
        catch (e: Exception){
            println("Caught Exception: ${e.message}")
        }
        val posts = async { fetchPost() }
        try {
            println("Posts after fetching: ${posts.await()}")
        }
        catch (e: Exception){
            println("Caught Exception: ${e.message}")
        }
        val comments = async { fetchComments() }
        try {
            println("Comments after fetching: ${comments.await()}")
        }
        catch (e: Exception){
            println("Caught Exception: ${e.message}")
        }
    }
}

@OptIn(DelicateCoroutinesApi::class)
fun main(){
    runBlocking {
        val handler = CoroutineExceptionHandler { _, e ->
            println("CoroutineExceptionHandler caught exp: ${e.message}")
        }
        println("\nSequential Execution: ")
        seqExecWithexp()

        println("\nParallel Execution: ")
        parExecWithExp(handler)
    }
}



