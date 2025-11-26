fun main()
{
    println("Введите сумму покупки: ")
    val amount = readln().toDoubleOrNull() ?: return println("Введено не число!")
    100
    println("Являетесь ли вы постоянным покупателем? (Да/Нет): ")
    val isRegular = readln() == "Да"

    var discount = 0.0

    if (amount >= 1001 && amount <= 10000)
    {
        discount = 100.0
    }
    else if (amount > 10000)
    {
        discount = amount * 0.05
    }
    if (isRegular == true)
    {
        discount += (amount - discount) * 0.01
    }

    val finalAmount = amount - discount

    println("Сумма покупки: $amount руб.")
    println("Скидка: $discount руб.")
    println("Итог оплаты: ${String.format("%.2f", finalAmount)} руб.")
}
