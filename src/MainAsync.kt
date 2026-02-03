import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay

suspend fun main()= coroutineScope{
    val res = async{
        println("Начало вычислений")
        delay(1000)
        10
    }
    println("Корутина запущена")
    val num = res.await()
    println("Результат: $num")
}