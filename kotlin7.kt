fun factoresPrimosArray(n: Int): Array<Int> {
    var num = n
    val factores = mutableListOf<Int>()
    var divisor = 2
    while (num > 1) {
        while (num % divisor == 0) {
            factores.add(divisor)
            num /= divisor
        }
        divisor++
    }
    return factores.toTypedArray()
}

fun main() {
    val num = 84
    println("Factores primos de $num (array): ${factoresPrimosArray(num).contentToString()}")
}
