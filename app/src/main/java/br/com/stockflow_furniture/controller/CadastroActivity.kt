package br.com.stockflow_furniture.controller

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.stockflow_furniture.R
import br.com.stockflow_furniture.databinding.ActivityCadastroBinding
import com.google.android.material.textfield.TextInputEditText

class CadastroActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCadastroBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.binding = ActivityCadastroBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.binding.txtLogar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        this.binding.btnCadastrar.setOnClickListener {
            startActivity(Intent(this, EstoqueActivity::class.java))
            finish()
        }

        this.binding.txtLimparCampos.setOnClickListener {
            this.limparCampos()
        }

    }

    fun limparCampos()
    {
        this.binding.edtNome.text?.clear()
        this.binding.edtEmail.text?.clear()
        this.binding.edtSenha.text?.clear()
        this.binding.edtNascimentoData.text?.clear()
    }
}