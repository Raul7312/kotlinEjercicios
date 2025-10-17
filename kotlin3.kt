fun mcd(a: Int, b: Int): Int = if (b == 0) a else mcd(b, a % b)

fun mcm(a: Int, b: Int): Int {
    return (a * b) / mcd(a, b)
}

fun main() {
    val a = 12
    val b = 18
    println("El MCM de $a y $b es ${mcm(a, b)}")
}