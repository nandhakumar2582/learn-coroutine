import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.concurrent.thread

fun main() {  //executed on the main thread

//    println("Main program starts: ${Thread.currentThread().name}")
//
//    Thread.sleep(7000) //pretending to do some work
//
//    print("Main program ends: ${Thread.currentThread().name}")
//
//    println("Main program starts: ${Thread.currentThread().name}")
//
//    thread {
//        println("Inner Thread  Starts ${Thread.currentThread().name}")
//        Thread.sleep(7000) //pretending to do some work
//        println("Inner Thread Ends ${Thread.currentThread().name}")
//    }
//
//    println("Main program ends: ${Thread.currentThread().name}")

    println("Main program starts: ${Thread.currentThread().name}")
   val parentJob = CoroutineScope(Dispatchers.Default).launch {
//        println("Inner Thread Starts ${Thread.currentThread().name}")
//        delay(2000) //pretending to do some work
//        println("Inner Thread Ends ${Thread.currentThread().name}")

//      val job1 = launch {
//           val result1 = getData1(Thread.currentThread().name)
//           println(result1)
//       }
//       job1.join()
//      val job2 = launch {
//           val result2 = getData2(Thread.currentThread().name)
//           println(result2)
//       }
       val job1: Deferred<String> = async {
          getData1(Thread.currentThread().name)

       }

      val job2: Deferred<String> = async {
           getData2(Thread.currentThread().name)
       }

       println(job1.await() + "\n${job2.await()}")
    }

    runBlocking { parentJob.join() }

    print("Main program ends: ${Thread.currentThread().name}")
}

private suspend fun getData1(threadName:String):String{
    println("Fake thread 1 Started $threadName")
    delay(2000)
    println("Fake thread 1 ended $threadName")
    return "Result 1"
}

private suspend fun getData2(threadName:String):String{
    println("Fake thread 2 Started $threadName")
    delay(2000)
    println("Fake thread 2 ended $threadName")
    return "Result 2"
}
