package com.alke.wallet.ui.billeteraVirtual

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Cargar datos usuario
        findViewById<TextView>(R.id.profileName).text = BilleteraVirtual.nombreUsuario
        findViewById<TextView>(R.id.profileEmail).text = BilleteraVirtual.emailUsuario
        findViewById<TextView>(R.id.profileBalance).text = "$%.2f".format(BilleteraVirtual.saldo)

        // Botón volver header
        findViewById<TextView>(R.id.btnBackProfile).setOnClickListener {
            finish()
        }

        // Botón editar perfil → Abre EditProfileActivity
        findViewById<MaterialButton>(R.id.editProfileButton).setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        // Botón volver al inicio
        findViewById<MaterialButton>(R.id.btnVolverHome).setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // Actualizar saldo cuando vuelve de otra pantalla
        findViewById<TextView>(R.id.profileBalance).text = "$%.2f".format(BilleteraVirtual.saldo)
        findViewById<TextView>(R.id.profileName).text = BilleteraVirtual.nombreUsuario
        findViewById<TextView>(R.id.profileEmail).text = BilleteraVirtual.emailUsuario
    }
}
