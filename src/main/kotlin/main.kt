import java.lang.Double.max
import kotlin.math.round

fun main() {
    // 1. Демонстрация типов данных
    val purchaseAmount: Int = 15_000      // Целое число (Int)
    val standardDiscount: Double = 100.0 // Дробное число (Double)
    val isLoyalCustomer: Boolean = true  // Логическое значение (Boolean)
    val currencySymbol: String = "руб."  // Строка (String)

    // 2. Использование val и var
    // val — для значений, которые не меняются (неизменяемые)
    // var — для результата, который мы будем пересчитывать
    val commissionRate = 0.0075
    val minCommission = 35.0
    var finalPrice: Double 

    // 3. Операции, сравнения и преобразование типов
    // При расчете комиссии используем toDouble() для корректного вычисления с дробью
    val calculatedCommission = purchaseAmount.toDouble() * commissionRate
    val actualCommission = if (calculatedCommission > minCommission) calculatedCommission else minCommission

    println("--- Задача №1: Комиссия ---")
    // 4. Строковые шаблоны (String Templates) вместо конкатенации (+)
    println("При переводе $purchaseAmount $currencySymbol комиссия составит: $actualCommission $currencySymbol")

    println("\n--- Задача №2: Склонение ---")
    val likes = 111
    // Логическое сравнение для выбора окончания
    val personType = if (likes % 10 == 1 && likes % 100 != 11) "человеку" else "людям"
    println("Понравилось $likes $personType")

    println("\n--- Задача №3: Расчет скидок ---")
    // Демонстрация цепочки условий (if-else if)
    finalPrice = when {
        purchaseAmount <= 1000 -> purchaseAmount.toDouble()
        purchaseAmount <= 10_000 -> purchaseAmount - standardDiscount
        else -> purchaseAmount * (1 - 0.05) // Скидка 5%
    }

    // Дополнительная скидка для лояльных клиентов
    if (isLoyalCustomer) {
        val loyaltyBonus = 0.01
        finalPrice *= (1 - loyaltyBonus)
    }

    // Форматированный вывод
    println("Сумма покупки: $purchaseAmount $currencySymbol")
    println("Статус лояльности: $isLoyalCustomer")
    println("Итого к оплате: $finalPrice $currencySymbol")
}
