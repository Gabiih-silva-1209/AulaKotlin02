fun main(){
    saudacao(nome = "Gabi")
}

fun saudacao(nome: String):Unit{
    println("Olá, $nome!")

}

fun SaudacaoPersonalizado(destinatario:String, saudacao:String){
    println("$saudacao,$destinatario!")
}