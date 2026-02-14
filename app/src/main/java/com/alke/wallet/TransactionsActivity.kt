package com.alke.wallet.ui.billeteraVirtual

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class TransactionsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transactions)

        val tvTransactions = findViewById<TextView>(R.id.tvTransactions)

        val transacciones = BilleteraVirtual.getTransacciones()
        if (transacciones.isEmpty()) {
            tvTransactions.text = "No hay transacciones registradas"
        } else {
            tvTransactions.text = transacciones.joinToString("\n\n")
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}
