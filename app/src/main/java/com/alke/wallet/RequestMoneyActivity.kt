package com.alke.wallet.ui.billeteraVirtual

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class RequestMoneyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.actividad_solicitud_dinero)

            val btnBackRequest = findViewById<TextView>(R.id.btnBackRequest)
            val etEmisor = findViewById<TextInputEditText>(R.id.etEmisor)
            val etMonto = findViewById<TextInputEditText>(R.id.etMonto)
            val btnRequest = findViewById<MaterialButton>(R.id.btnRequest)
            val btnCancelar = findViewById<MaterialButton>(R.id.btnCancelar)

            btnBackRequest.setOnClickListener {
                finish()
            }

            btnRequest.setOnClickListener {
                val emisor = etEmisor.text.toString()
                val montoStr = etMonto.text.toString()

                when {
                    emisor.isEmpty() -> {
                        Toast.makeText(this, "❌ Ingresa email del emisor", Toast.LENGTH_SHORT).show()
                    }
                    montoStr.isEmpty() -> {
                        Toast.makeText(this, "❌ Ingresa monto", Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        val monto = montoStr.toDoubleOrNull()
                        if (monto != null && monto > 0) {
                            if (BilleteraVirtual.solicitarDinero(monto, emisor)) {
                                Toast.makeText(this, "✅ $$monto recibido de $emisor", Toast.LENGTH_LONG).show()
                                finish()
                            } else {
                                Toast.makeText(this, "❌ Error al recibir", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            Toast.makeText(this, "❌ Monto inválido", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }

            btnCancelar.setOnClickListener {
                finish()
            }

        } catch (e: Exception) {
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
