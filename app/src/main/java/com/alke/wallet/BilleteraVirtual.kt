package com.alke.wallet.models

object BilleteraVirtual {
    var saldo: Double = 10000.0
        private set

    var nombreUsuario: String = "Usuario Demo"
    var emailUsuario: String = "demo@alke.com"

    private val transacciones = mutableListOf<String>()

    fun enviarDinero(monto: Double, receptor: String): Boolean {
        return if (monto > 0 && saldo >= monto) {
            saldo -= monto
            transacciones.add("✅ Enviado $$monto a $receptor")
            true
        } else {
            false
        }
    }

    fun solicitarDinero(monto: Double, emisor: String): Boolean {
        return if (monto > 0) {
            saldo += monto
            transacciones.add("✅ Recibido $$monto de $emisor")
            true
        } else {
            false
        }
    }

    fun depositarDinero(monto: Double): Boolean {
        return if (monto > 0) {
            saldo += monto
            true
        } else {
            false
        }
    }

    fun getTransacciones(): List<String> = transacciones.toList()

    fun resetearSaldo() {
        saldo = 10000.0
        transacciones.clear()
    }
}
