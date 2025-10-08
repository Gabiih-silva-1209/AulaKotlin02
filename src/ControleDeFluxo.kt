fun main() {
    val diaDaSemana = 5
    when (diaDaSemana) {
        1 -> println("Domingo")
        2 -> println("Segunda-feira")
        3 -> println("Terça-feira")
        4 -> println("Quarta-feira")
        5 -> println("Quinta-feira")
        6 -> println("Sexta-feira")
        7 -> println("Sábado")
        else -> println("Dia da semana inválido")
    }

    val caractere = 'a'
    when (caractere.lowercaseChar()) {
        'a', 'e', 'i', 'o', 'u' -> println("$caractere é uma vogal!")
        else -> println("$caractere é uma consoante")
    }
}
