fun main() {
    // Criando instâncias das pessoas usando a classe Pessoa
    val pessoa1 = Pessoa("Naty", 9)
    val pessoa2 = Pessoa("Ysa", 14)

    // Imprimindo o nome da pessoa1 (acesso a partir da instância)
    println("Nome da pessoa 01 = ${pessoa1.nome}")

    // Chamando o método apresentar para cada pessoa
    pessoa1.apresentar()
    pessoa2.apresentar()

    // Alterando a idade de pessoa1 e chamando o método novamente
    pessoa1.idade = 31
    pessoa1.apresentar()
}

class Pessoa(val nome: String, var idade: Int) {

    // Método para apresentar a pessoa
    fun apresentar() {
        println("Olá, meu nome é $nome e eu tenho $idade anos!!")
    }

    // Método adicional para apresentar novamente
    fun apresenta() {
        println("Olá, meu nome é $nome e eu tenho $idade anos!!!")
    }
}
