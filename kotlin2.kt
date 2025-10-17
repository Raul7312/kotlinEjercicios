fun mcd(a: Int, b: Int): Int {
    return if (b == 0) a else mcd(b, a % b)
}

fun main() {
    val a = 48
    val b = 18
    println("El MCD de $a y $b es ${mcd(a, b)}")
}
