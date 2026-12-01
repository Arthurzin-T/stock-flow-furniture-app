package br.com.stockflow_furniture.model.service

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexaoBD(context: Context) : SQLiteOpenHelper(context, "bd_stockflow", null, 1) {
    override fun onCreate(bd_stockflow: SQLiteDatabase?) {
        bd_stockflow!!.execSQL("(create table tb_produto)" +
                "pkidproduto integer not null autoincrement primary key" +
                "nome_produto varchar(255) not null" +
                "preco_produto double not null" +
                "quantidade_produto integer")
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }

}