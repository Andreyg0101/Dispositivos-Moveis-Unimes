package br.unimes.appsoma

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
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSomar = findViewById<Button>(R.id.btn_somar)
        val btnMultiplica = findViewById<Button>(R.id.btn_mult)
        val btnSubtrair = findViewById<Button>(R.id.btn_subt)
        val btnDivisao = findViewById<Button>(R.id.btn_div)
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Resultado")
        btnSomar.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1 + num2
            builder.setMessage("A soma é: $soma")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnMultiplica.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val multiplicar = num1 * num2
            builder.setMessage("A multiplicação é: $multiplicar")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnSubtrair.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val subtrair = num1 - num2
            builder.setMessage("A subtração é: $subtrair")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnDivisao.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()

            if (num1 == 0||num2 == 0) {
                builder.setMessage("Os números devem ser maior que 0")
                val alert = builder.create()
                alert.show()
            } else {
                val divisao = num1 / num2
                builder.setMessage("A divisão é: $divisao")
                val alert = builder.create()
                alert.show()

                edtNum1.text.clear()
                edtNum2.text.clear()
            }
        }
            }
        }


