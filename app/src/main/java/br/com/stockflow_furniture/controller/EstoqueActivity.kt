package br.com.stockflow_furniture.controller

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.stockflow_furniture.CustomAdapter
import br.com.stockflow_furniture.R
import br.com.stockflow_furniture.databinding.ActivityEstoqueBinding
import br.com.stockflow_furniture.model.dao.ProdutoDAO
import br.com.stockflow_furniture.model.dto.Produto
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class EstoqueActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEstoqueBinding
    private lateinit var objProdutoDAO: ProdutoDAO
    private lateinit var lista : MutableList<Produto>
    private lateinit var listProdutoAdapter : CustomAdapter
    private lateinit var alterar : MenuItem
    private lateinit var excluir : MenuItem
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityEstoqueBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.binding.btnCadastrarProduto.setOnClickListener {
            startActivity(Intent(this, CadastroProdutoActivity::class.java))
            finish()
        }

        this.listarProdutos()

    }

    fun listarProdutos()
    {
        this.objProdutoDAO = ProdutoDAO(this)
        this.lista = objProdutoDAO.listarPordutos().toMutableList()

        listProdutoAdapter = CustomAdapter(
            this.lista,
            onAlterarClick = { produto, _ ->
                val i = Intent(this, CadastroProdutoActivity::class.java)
                i.putExtra("produtoAAlterar", produto)
                startActivity(i)
            },
            onExcluirClick = { produto, position ->
//                AlertDialog.Builder(this)
//                    .setTitle("Atenção")
//                    .setMessage("Tem certeza que deseja escluir este produto?\n" + """
//                        Nome: ${produto.nome}
//                        Preço: ${produto.preco}
//                        Quantidade: ${produto.quantidade}
//                    """.trimIndent())
//                    .setPositiveButton("Sim", {_, _ ->
//                        this.listProdutoAdapter.removerItem(position)
//                        this.objProdutoDAO.excluirProduto(produto)
//                        Toast.makeText(this, "Produto excluido com sucesso", Toast.LENGTH_SHORT).show()
//                    })
//                    .setNegativeButton("Não", null)
//                    .create()
//                    .show()
                    showDeleteProductDialog(produto) {
                        this.listProdutoAdapter.removerItem(position)
                        this.objProdutoDAO.excluirProduto(produto)
                        Toast.makeText(this, "Produto excluido com sucesso", Toast.LENGTH_SHORT).show()
                    }
            }
        )

        val recyclerView: RecyclerView = this.binding.lstProdutos
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = listProdutoAdapter

        //val adpater = ProdutoListAdapter(this, lista)
        //this.binding.lstProdutos.adapter = adpater
    }

    fun showDeleteProductDialog(produto: Produto, onConfirmDelete: (Produto) -> Unit) {
        val dialogView = layoutInflater.inflate(R.layout.alert_dialog, null)

        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogView)
            .setCancelable(true)
            .create()

        val produtoInfo = dialogView.findViewById<TextView>(R.id.txt_produto_info)
        val btnCancel = dialogView.findViewById<MaterialButton>(R.id.btnCancelDelete)
        val btnConfirm = dialogView.findViewById<MaterialButton>(R.id.btnConfirmDelete)

        produtoInfo.text = """
            Nome: ${produto.nome}
            Unidade: ${produto.quantidade}
        """.trimIndent()

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnConfirm.setOnClickListener {
            btnConfirm.isEnabled = false
            onConfirmDelete(produto)
            dialog.dismiss()
        }

        dialog.show()
    }

//    override fun onCreateContextMenu(
//        menu: ContextMenu?,
//        v: View?,
//        menuInfo: ContextMenu.ContextMenuInfo?
//    )
//    {
//        menuInflater.inflate(R.menu.menu_contexto, menu)
//
//        this.alterar = menu!!.findItem(R.id.itm_alterar)
//        this.excluir = menu.findItem(R.id.itm_excluir)
//
//        this.alterar.setOnMenuItemClickListener {   menuItem ->
//            val produtoDaTela = menuItem.menuInfo as AdapterView.AdapterContextMenuInfo
//            val objProdutoAAlterar = this.lista[produtoDaTela.position]
//
//            val i = Intent(this, CadastroProdutoActivity::class.java)
//            i.putExtra("produtoAAlterar", objProdutoAAlterar)
//            startActivity(i)
//
//            true
//        }
//
//        this.excluir.setOnMenuItemClickListener { menuItem ->
//            val produtoDaTela = menuItem.menuInfo as AdapterView.AdapterContextMenuInfo
//            val objProdutoAExcluir = this.lista[produtoDaTela.position]
//
//            AlertDialog.Builder(this)
//                .setIcon(R.drawable.produto_icon)
//                .setTitle("ATENÇÃO!!!")
//                .setMessage("Tem certeza que desseja excluir esse produto? $objProdutoAExcluir")
//                .setNegativeButton("Não", null)
//                .setPositiveButton("Sim", {_, _ ->
//                    this.objProdutoDAO.excluirProduto(objProdutoAExcluir)
//                    this.lista.remove(objProdutoAExcluir)
//                    this.binding.lstProdutos.invalidateViews()
//                    Toast.makeText(this, "Produto excluido com sucesso", Toast.LENGTH_SHORT).show()
//                })
//                .create()
//                .show()
//
//            true
//        }
//    }
}