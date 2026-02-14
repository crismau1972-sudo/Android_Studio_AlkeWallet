package com.alke.wallet.ui.billeteraVirtual

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.alke.wallet.R
import com.alke.wallet.models.BilleteraVirtual

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etNombre = findViewById<TextInputEditText>(R.id.etNombreEdit)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmailEdit)
        val btnGuardar = findViewById<MaterialButton>(R.id.btnGuardarCambios)
        val btnCancelar = findViewById<MaterialButton>(R.id.btnCancelarEdit)

        // Cargar datos actuales
        etNombre.setText(BilleteraVirtual.nombreUsuario)
        etEmail.setText(BilleteraVirtual.emailUsuario)

        // Botón volver header
        findViewById<TextView>(R.id.btnBackEdit).setOnClickListener {
            finish()
        }

        btnGuardar.setOnClickListener {
            val nuevoNombre = etNombre.text.toString()
            val nuevoEmail = etEmail.text.toString()

            if (nuevoNombre.isNotEmpty() && nuevoEmail.isNotEmpty()) {
                BilleteraVirtual.nombreUsuario = nuevoNombre
                BilleteraVirtual.emailUsuario = nuevoEmail
                Toast.makeText(this, "✅ Perfil actualizado", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "❌ Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancelar.setOnClickListener {
            finish()
        }
    }
}
