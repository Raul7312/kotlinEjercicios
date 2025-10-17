fun esPrimo(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}

fun primerosPrimos(cantidad: Int): List<Int> {
    val primos = mutableListOf<Int>()
    var num = 2
    while (primos.size < cantidad) {
        if (esPrimo(num)) primos.add(num)
        num++
    }
    return primos
}

fun main() {
    val cantidad = 10
    println("Los primeros $cantidad números primos son: ${primerosPrimos(cantidad)}")
}
