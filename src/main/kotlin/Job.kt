package org.example

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Job and it's properties
@OptIn(ExperimentalCoroutinesApi::class)
fun main() = runBlocking{
    val job = launch{
        repeat(3){
                i -> println("Coroutine $i")
                delay(500)
        }
    }
    println("Is Job Active - ${job.isActive}")
    println("Is Job Cancelled - ${job.isCancelled}")
    println("Is Job Completed - ${job.isCompleted}")
    println("Job Children - ${job.children}")
    delay(1000)
    job.cancel()
    delay(1)
//    job.join()
    println("After Job")
    println("Is Job Active - ${job.isActive}")
    println("Is Job Cancelled - ${job.isCancelled}")
    println("Is Job Completed - ${job.isCompleted}")
    println("Job Children - ${job.children}")
}