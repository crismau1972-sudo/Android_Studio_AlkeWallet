package com.alke.wallet.ui.billeteraVirtual

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class SendMoneyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_send_money)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        val etMonto = findViewById<EditText>(R.id.etMonto)
        val etReceptor = findViewById<EditText>(R.id.etReceptor)
        val btnEnviarDinero = findViewById<Button>(R.id.btnEnviarDinero)

        btnBack.setOnClickListener {
            finish()
        }

        btnEnviarDinero.setOnClickListener {
            val montoStr = etMonto.text.toString()
            val receptor = etReceptor.text.toString()

            if (montoStr.isEmpty() || receptor.isEmpty()) {
                Toast.makeText(this, "❌ Completa monto y receptor", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monto = montoStr.toDoubleOrNull()
            if (monto == null || monto <= 0) {
                Toast.makeText(this, "❌ Monto inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (BilleteraVirtual.enviarDinero(monto, receptor)) {
                Toast.makeText(this, "✅ $$monto enviado a $receptor", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "❌ Saldo insuficiente", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
