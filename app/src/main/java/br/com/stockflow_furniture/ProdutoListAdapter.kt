package br.com.stockflow_furniture

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import br.com.stockflow_furniture.model.dto.Produto

class ProdutoListAdapter(
    contexto : Context,
    private val produtos: List<Produto>
) : ArrayAdapter<Produto>(contexto, 0, produtos) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.produto_layout, parent, false)

        val produto = produtos[position]

        val txtNome = view.findViewById<TextView>(R.id.txt_nome_produto)
        val txtQuantidade = view.findViewById<TextView>(R.id.txt_quantidade_produto)
        val txtPreco = view.findViewById<TextView>(R.id.txt_preco_produto)

        txtNome.text = produto.nome
        txtQuantidade.text = "Quantidade: ${produto.quantidade}"
        txtPreco.text = "R$ %.2f".format(produto.preco)

        return view
    }
}