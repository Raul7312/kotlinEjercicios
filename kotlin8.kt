fun esNumeroArmstrong(n: Int): Boolean {
    val digitos = n.toString().map { it.digitToInt() }
    val potencia = digitos.size
    val suma = digitos.sumOf { Math.pow(it.toDouble(), potencia.toDouble()).toInt() }
    return suma == n
}

fun main() {
    val num = 153
    println("¿$num es un número Armstrong? ${esNumeroArmstrong(num)}")
}
