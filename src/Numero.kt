fun main() {
    val numero = 10
    if (numero > 0) {
        println("$numero é positivo!")
    } else if (numero < 0) {
        println("$numero é negativo!")
    } else {
        println("$numero é Zero!")
    }
    val idade = 18
    val status = if (idade > 18) {
        "Adulto!"
    } else {
        "Menor!"
    }
    println("Status = $status")
}