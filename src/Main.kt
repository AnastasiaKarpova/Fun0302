import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

suspend fun main()= coroutineScope {
    launch{
        for(i in 1..5){
            println("Работаю в корутине")
        }
    }
    for (i in 1..5){
        println("Работаю в main")
    }
}