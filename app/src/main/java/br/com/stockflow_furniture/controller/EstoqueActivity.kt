package br.com.stockflow_furniture.controller

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.stockflow_furniture.ProdutoListAdapter
import br.com.stockflow_furniture.R
import br.com.stockflow_furniture.databinding.ActivityEstoqueBinding
import br.com.stockflow_furniture.model.dao.ProdutoDAO

class EstoqueActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEstoqueBinding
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
        }

        this.listarProdutos()
    }

    fun listarProdutos()
    {
        val objProdutoDAO = ProdutoDAO(this)

        val adpater = ProdutoListAdapter(this, objProdutoDAO.listarPordutos())

        this.binding.lstProdutos.adapter = adpater
    }
}