package br.com.stockflow_furniture.model.dto

class Produto {
    var id : Int = 0
    var nome : String? = null
    var preco : Double = 0.0
    var quantidade : Int = 0

    override fun toString(): String {
        return """
            ID: $id
            Nome: $nome
            Preco: $preco
            Quantidade: $quantidade
        """.trimIndent()
    }
}