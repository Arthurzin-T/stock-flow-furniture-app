package br.com.stockflow_furniture

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import br.com.stockflow_furniture.model.dto.Produto

class CustomAdapter(
    private var itens: MutableList<Produto>,
    private val onAlterarClick: (Produto, Int) -> Unit,
    private val onExcluirClick: (Produto, Int) -> Unit
) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val produtoNome: TextView = view.findViewById(R.id.txt_nome)
        val produtoQuantidade: TextView = view.findViewById(R.id.txt_quantidade)
        val produtoPreco: TextView = view.findViewById(R.id.txt_preco)
        val produtoAviso: TextView = view.findViewById(R.id.txt_aviso)

        val btnAlterar: Button = view.findViewById(R.id.btn_alterar_produto)
        val btnExlcuir: Button = view.findViewById(R.id.btn_excluir_produto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.produto_layout, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = itens[position]

        holder.produtoNome.setText(produto.nome)
        holder.produtoQuantidade.setText("und: ${produto.quantidade}")
        holder.produtoPreco.setText("R$ %.2f".format(produto.preco))

        val cor: Int = if (produto.quantidade < 10) {
            Color.RED
        } else if (produto.quantidade >= 10 && produto.quantidade < 30) {
            Color.rgb(255, 200, 0)
        } else {
            Color.GREEN
        }

        val aviso: String = if (produto.quantidade < 10) {
            "Estoque baixo"
        } else if (produto.quantidade >= 10 && produto.quantidade < 30) {
            "Estoque médio"
        } else {
            "Estoque ideal"
        }

        holder.produtoAviso.setTextColor(cor)
        holder.produtoAviso.setText(aviso)

        holder.btnAlterar.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition

            if (currentPos != RecyclerView.NO_POSITION) {
                onAlterarClick(itens[currentPos], currentPos)

            }
        }

        holder.btnExlcuir.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                onExcluirClick(itens[currentPos], currentPos)
            }
        }
    }

    override fun getItemCount(): Int = itens.size

    fun removerItem(position: Int) {
        if (position in itens.indices) {
            itens.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun atualizarLista(novaLista: List<Produto>) {
        itens = novaLista.toMutableList()
        notifyDataSetChanged()
    }
}