fun main() {
    print("Введите сумму перевода: ")
    val input = readln()

    try {
        val amount = input?.toDouble() ?: 0.0

        if (amount <= 0)
        {
            println("Сумма должна быть больше 0")
            return
        }
        val comis = amount * 0.0075

        println("Сумма перевода ${"%.2f".format(amount)} руб.")
        println("Комиссия ${"%.2f".format(comis)} руб.")
        println("Сумма ${"%.2f".format(amount + comis)} руб.")
    }
    catch (e: NumberFormatException)
    {
        println("Введите корректное число")
    }
}