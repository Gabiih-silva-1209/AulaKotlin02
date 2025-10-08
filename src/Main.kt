fun main() {
    val nome = "Gabi"
    println("Ola meu nome e $nome")

    var idade = 30
    println("minha idade e $idade")
    idade = 31
    println("minha  agora idade é $idade")

    println("\n\n --- Desclações Explicitas ---")
    val pi: Double = 3.14459
    var mensagem: String = "Seja bem vindo ao Kotlin!"
    var isAtivo: Boolean = true

    println("o valor de pi e: $pi")
    println("Mensagem: $mensagem")
    println("Está ativo? $isAtivo")

    println("--\n Tipos Numéricos --")
    val numeroInteiro: Int = 100
    val numeroLongo: Long = 100000000000L
    val numeroDecimal: Float = 10.5f
    val numeroDecimalDuplo: Double = 45.58
}


fun main(){
    saudacao(nome = "Gabi")
}

fun saudacao(nome: String):Unit{
    println("Olá, $nome!")

}

fun SaudacaoPersonalizado(destinatario:String, saudacao:String){
    println("$saudacao,$destinatario!")
}

fun somar(a: Int, b: Int): Int{
    return
}

fun main(){
    saudacao(nome="Ysa")
    SaudacaoPersonalizado(destinatario = "Professor", saudacao = "Bom dia!")
}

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

    val diadaSemana = 5
    when (diadaSemana) {
        1 -> println("Domingo")
        2 -> println("Segunda-feira")
        3 -> println("Terça-feira")
        4 -> println("Quarta-feira")
        5 -> println("Quinta-feira")
        6 -> println("Sexta-feira")
        7 -> println("Sábado")
        else -> println("Dia da semana Inválido")
    }

    val caractere = 'a'
    when (caractere) {
        'a', 'e', 'i', 'o', 'u' -> println("$caractere é uma vogal!")
        else -> println("$caractere é uma consoante")
    }

    //Loop -> Laços de Repetição com for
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

    //Loops -> Laços de Repetição com While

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
    fun main(){
val pessoa1 = ("Naty",09)
    val pessoa2 = ("Ysa", 14)
println("Nome da pesssoa 01 = ${pessoa1.nome}")
    }
class Pessoa(val nome:String, var idade:Int){
    fun apresentar() {
        println("Olá, meu nome é $nome e eu tenho $idade anos!!")
    }
        println("Nome da pesssoa 02 = ${pessoa2.nome}")
    fun apresenta(){
        println("Olá, meu nome é $nome e eu tenho $idade anos!!!" )

        pessoa1.apresenta()
        pessoa2.apresenta()
}
    class Pessoa(val nome:String, var idade: Int){
        fun apresenta(){
            println("Olá, meu nome é $nome e eu tenho $idade anos!" )
            pessoa1.idade =31
            pessoa1.apresentar()
        }

        //Data classes

        val produto1 = Produto("Notebook". 3500.0)
        val produto2 = Produto ("Teclado". 3500.0)
                val produto3 = Produto ("Fone game". 250.0)

        data class Produto(val nome: String, val preco: Double)
    }
}


