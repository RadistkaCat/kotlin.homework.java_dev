import java.lang.Double.max
import kotlin.math.round

fun main() {
    // Задача №1 Денежные переводы
    val amount = 10000
    val comissionRate = 0.0075
    val minComission: Double = 35.0

    println("Комиссия составит: " + max(minComission, round(amount*comissionRate)))

    // Задача №2 Люди человеки
    val likes = 112
    var who = ""

    who = if (likes % 10 == 1 && likes % 100 != 11) {
        "человеку" }
    else "людям"

    println("Публикация понравилась $likes $who")

    // Задача №3
    val discount_1 = 100
    val discount_rate = 0.05
    val isLoyal = true

    val sum = 15_000
    var result: Double = 0.0

    if (sum <= 1000){result = sum.toDouble()
    }
    if (1000 < sum && sum <= 10_000) {result = (sum - discount_1).toDouble()
    }
    if (10_000 < sum) {result = sum * (1-discount_rate)}
    if(isLoyal) {result = result*(1-0.01)}

    println("Итоговая стоимость покупки $result")


}