fun main() {
    var likes = readln().toIntOrNull()

    val message = when
    {

        likes!! % 10 == 1 && likes % 100 != 11 -> "Лайк"
        likes!! % 10 in 2..4 && (likes % 100 < 10 || likes % 100 >= 20) -> "Лайка"
        else -> "Лайков"
    }
    println("$likes $message")
}