package com.alke.wallet.ui.billeteraVirtual

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.alke.wallet.R

class SignupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val nombreInput = findViewById<TextInputEditText>(R.id.nombreInput)
        val emailInput = findViewById<TextInputEditText>(R.id.emailInput)
        val telefonoInput = findViewById<TextInputEditText>(R.id.telefonoInput)
        val passwordInput = findViewById<TextInputEditText>(R.id.passwordInput)
        val confirmPasswordInput = findViewById<TextInputEditText>(R.id.confirmPasswordInput)
        val signupButton = findViewById<MaterialButton>(R.id.signupButton)
        val loginLink = findViewById<TextView>(R.id.loginLink)

        signupButton.setOnClickListener {
            val nombre = nombreInput.text.toString()
            val email = emailInput.text.toString()
            val telefono = telefonoInput.text.toString()
            val password = passwordInput.text.toString()
            val confirmPassword = confirmPasswordInput.text.toString()

            when {
                nombre.isEmpty() || email.isEmpty() || telefono.isEmpty() ||
                        password.isEmpty() || confirmPassword.isEmpty() -> {
                    Toast.makeText(this, "❌ Completa todos los campos", Toast.LENGTH_SHORT).show()
                }
                password != confirmPassword -> {
                    Toast.makeText(this, "❌ Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                }
                password.length < 6 -> {
                    Toast.makeText(this, "❌ Contraseña mínimo 6 caracteres", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this, "✅ Cuenta creada", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }
        }

        loginLink.setOnClickListener {
            finish()
        }
    }
}
