package br.com.stockflow_furniture.model.service

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexaoBD(contexto: Context) : SQLiteOpenHelper(
    contexto, "bd_stock_flow", null, 1) {
    override fun onCreate(bd_stock_flow: SQLiteDatabase?) {
        bd_stock_flow!!.execSQL("create table tb_produtos(" +
                "pkidproduto integer primary key autoincrement not null," +
                "nome_produto varcahar(255) not null," +
                "preco_produto double not null," +
                "quantidade_produto integer not null)"
        )
    }


    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }

}