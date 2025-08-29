package br.unimes.appleiohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNum1 = findViewById<EditText>(R.id.edt_tensao)
        val edtNum2 = findViewById<EditText>(R.id.edt_resis)
        val edtNum3 = findViewById<EditText>(R.id.edt_corr)
        val btnCalcular = findViewById<Button>(R.id.btn_calc)
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Resultado")
        btnCalcular.setOnClickListener {
            val num1 = edtNum1.text.toString()
            val num2 = edtNum2.text.toString()
            val num3 = edtNum3.text.toString()

            if ((num1.isEmpty() && num2.isEmpty()) || (num1.isEmpty() && num3.isEmpty()) || (num2.isEmpty() && num3.isEmpty())) {
                builder.setMessage("Preencha pelo menos dois valores!")
                val alert = builder.create()
                alert.show()
                return@setOnClickListener
            }
            if (num3.isEmpty()) {
                val corrente = num1.toDouble() / num2.toDouble()
                builder.setMessage("Valor da corrente = $corrente")
                val alert = builder.create()
                alert.show()
            }
            if (num2.isEmpty()) {
                val resistencia = num1.toDouble() / num3.toDouble()
                builder.setMessage("Valor da Resistência = $resistencia")
                val alert = builder.create()
                alert.show()
            }
            if (num1.isEmpty()) {
                val tensao = num2.toDouble() * num3.toDouble()
                builder.setMessage("Valor da Tensão = $tensao")
                val alert = builder.create()
                alert.show()
            }


        }
    }
}