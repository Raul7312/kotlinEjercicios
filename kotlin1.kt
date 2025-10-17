fun factorial(n: Int): Long {
    var resultado = 1L
    for (i in 1..n) resultado *= i
    return resultado
}

fun main() {
    val num = 5
    println("El factorial de $num es ${factorial(num)}")
}
