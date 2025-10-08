fun main() {
    val frutas = listOf("Maçã", "Banana", "Laranja", "Uva")
    for (fruta in frutas) {
        println("Eu gosto de $fruta")
    }

    for (i in 5 downTo 1 step 2) {
        println("Contagem regressiva = $i")
    }

    for (i in 10 downTo 1 step 2) {
        println("Contagem regressiva = $i")
    }

    var contador = 0
    while (contador < 5) {
        println("While loop = $contador")
        contador++
    }

    var cont = 0
    do {
        println("Do-While loop = $cont")
        cont++
    } while (cont < 0)
}
