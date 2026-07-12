package com.banco.command;

import com.banco.model.CuentaBancaria;

/**
 * PATRON COMMAND
 *
 * Comando concreto para transferir dinero entre dos cuentas.
 *
 * Responsabilidad:
 * - Retirar dinero de la cuenta origen.
 * - Depositar dinero en la cuenta destino.
 *
 * Nota:
 * En un sistema real, esta operacion deberia manejar transacciones.
 * Para el proyecto academico, se mantiene simple y entendible.
 */
public class TransferenciaCommand implements OperacionCommand {

    private final CuentaBancaria cuentaOrigen;
    private final CuentaBancaria cuentaDestino;
    private final double monto;

    public TransferenciaCommand(CuentaBancaria cuentaOrigen, CuentaBancaria cuentaDestino, double monto) {
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        // Primero se retira. Si no hay saldo suficiente, se lanza error y no se deposita.
        cuentaOrigen.retirar(monto);

        // Si el retiro fue correcto, se deposita en la cuenta destino.
        cuentaDestino.depositar(monto);
    }
}
