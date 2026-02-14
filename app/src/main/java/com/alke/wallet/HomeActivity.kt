package com.alke.wallet.ui.billeteraVirtual

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        actualizarSaldo()

        findViewById<MaterialButton>(R.id.sendMoneyButton).setOnClickListener {
            startActivity(Intent(this, SendMoneyActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.receiveMoneyButton).setOnClickListener {
            startActivity(Intent(this, RequestMoneyActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnTransactions).setOnClickListener {
            startActivity(Intent(this, TransactionsActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarSaldo()
    }

    private fun actualizarSaldo() {
        findViewById<TextView>(R.id.balanceText).text = "$%.2f".format(BilleteraVirtual.saldo)
    }
}
