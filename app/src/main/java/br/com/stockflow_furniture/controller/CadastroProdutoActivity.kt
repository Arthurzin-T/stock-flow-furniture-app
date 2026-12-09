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

        this.binding.btnSlvarProduto.setOnClickListener {
            val objProduto = Produto()
            val objProdutoDAO = ProdutoDAO(this)

            objProduto.nome = this.binding.edtNomeProduto.text.toString()
            objProduto.preco = this.binding.edtPrecoProduto.text.toString().toDouble()
            objProduto.quantidade = this.binding.edtQuantidadeProduto.text.toString().toInt()

            objProdutoDAO.cadastrarProduto(objProduto)

            startActivity(Intent(this, EstoqueActivity::class.java))
        }

        this.binding.txtVoltarEstoque.setOnClickListener {
            startActivity(Intent(this, EstoqueActivity::class.java))
        }
    }
}