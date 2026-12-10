package br.com.stockflow_furniture.controller

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.stockflow_furniture.R
import br.com.stockflow_furniture.databinding.ActivityCadastroProdutoBinding
import br.com.stockflow_furniture.model.dao.ProdutoDAO
import br.com.stockflow_furniture.model.dto.Produto

class CadastroProdutoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCadastroProdutoBinding
    private var objProduto: Produto? = null
    private lateinit var objProdutoDAO: ProdutoDAO
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityCadastroProdutoBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        this.objProdutoDAO = ProdutoDAO(this)

        if (intent.hasExtra("produtoAAlterar"))
        {
            this.objProduto = intent.getSerializableExtra("produtoAAlterar") as Produto

            this.binding.edtNomeProduto.setText(this.objProduto!!.nome)
            this.binding.edtPrecoProduto.setText(this.objProduto!!.preco.toString())
            this.binding.edtQuantidadeProduto.setText(this.objProduto!!.quantidade.toString())

            this.binding.txtRegistrarEAlterar.setText("ALterar Produto")
            this.binding.btnSlvarProduto.setText("ALTERAR")
            this.binding.txtMudarCampos.setText("Altera os dados que deseja do produto")



        }

        this.binding.btnSlvarProduto.setOnClickListener {
            if(this.objProduto == null)
            {
                this.objProduto = Produto()
                objProduto!!.nome = this.binding.edtNomeProduto.text.toString()
                objProduto!!.preco = this.binding.edtPrecoProduto.text.toString().toDouble()
                objProduto!!.quantidade = this.binding.edtQuantidadeProduto.text.toString().toInt()

                objProdutoDAO.cadastrarProduto(this.objProduto!!)

                startActivity(Intent(this, EstoqueActivity::class.java))
            } else {
                objProduto!!.nome = this.binding.edtNomeProduto.text.toString()
                objProduto!!.preco = this.binding.edtPrecoProduto.text.toString().toDouble()
                objProduto!!.quantidade = this.binding.edtQuantidadeProduto.text.toString().toInt()

                this.objProdutoDAO.alterarProduto(this.objProduto!!)

                startActivity(Intent(this, EstoqueActivity::class.java))
            }


        }

        this.binding.txtVoltarEstoque.setOnClickListener {
            startActivity(Intent(this, EstoqueActivity::class.java))
        }
    }
}