data class Produto(val nome: String, val preco: Double)

fun main() {
    val produto1 = Produto("Notebook", 3500.0)
    val produto2 = Produto("Teclado", 200.0)
    val produto3 = Produto("Fone gamer", 250.0)

    println("\n--- Lista de Produtos ---")
    println(produto1)
    println(produto2)
    println(produto3)
}
