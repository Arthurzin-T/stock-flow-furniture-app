package br.com.stockflow_furniture.model.dto

class Produto {
    val id: Int = 0
    val nome: String? = null
    val preco: Double = 0.0
    val quantidade: Int = 0

    override fun toString(): String {
        return """
            ID: $id
            Nome: $nome
            Preço: $preco
            Quantidade $quantidade
        """.trimIndent()
    }
}