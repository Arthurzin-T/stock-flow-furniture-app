package br.com.stockflow_furniture.model.dao

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import br.com.stockflow_furniture.model.dto.Produto
import br.com.stockflow_furniture.model.service.ConexaoBD

class ProdutoDAO(contexto : Context) {
    private var objConexaoBD : ConexaoBD = ConexaoBD(contexto)
    private var bdStockFlow : SQLiteDatabase = this.objConexaoBD.writableDatabase

    fun cadastrarProduto(objProduto: Produto)
    {
        val camposEValores : ContentValues = ContentValues()
        camposEValores.put("nome", objProduto.nome)
        camposEValores.put("preco", objProduto.preco)
        camposEValores.put("quantidade", objProduto.quantidade)

        this.bdStockFlow.insert("tb_produtos", null, camposEValores)

    }

    fun listarPordutos() : List<Produto>
    {
        val listaDeProdutos : MutableList<Produto> = ArrayList()

        val campos = arrayOf("*")
        // * no sql pega todos os campos de uma table, ou seja, SELECT * FROM tb_produto =  SELECT pkidproduto FROM tb_produto

        val cursor = this.bdStockFlow.query(
            "tb_produtos", campos, null, null, null, null, null)

        while (cursor.moveToNext())
        {
            val objProduto = Produto()

            objProduto.id = cursor.getInt(0)
            objProduto.nome = cursor.getString(1)
            objProduto.preco = cursor.getDouble(2)
            objProduto.quantidade = cursor.getInt(3)

            listaDeProdutos.add(objProduto)
        }
        cursor.close()

        return listaDeProdutos
    }

    fun alterarProduto(objProduto: Produto)
    {
        val camposEValores : ContentValues = ContentValues()
        camposEValores.put("nome", objProduto.nome)
        camposEValores.put("preco", objProduto.preco)
        camposEValores.put("quantidade", objProduto.quantidade)

        this.bdStockFlow.update(
            "tb_produtos",
            camposEValores,
            "pkidproduto = ?",
            arrayOf(objProduto.id.toString())
        )
    }

    fun excluirProduto(objProduto: Produto)
    {
        this.bdStockFlow.delete("tb_produtos", "pkidproduto = ?", arrayOf(objProduto.id.toString()))
    }


}