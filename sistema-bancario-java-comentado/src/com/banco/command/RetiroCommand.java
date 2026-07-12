package com.banco.command;

import com.banco.model.CuentaBancaria;

/**
 * PATRON COMMAND
 *
 * Comando concreto para realizar un retiro.
 *
 * Responsabilidad:
 * - Encapsular la accion de retirar dinero.
 * - Separar la operacion del servicio principal.
 */
public class RetiroCommand implements OperacionCommand {

    private final CuentaBancaria cuenta;
    private final double monto;

    public RetiroCommand(CuentaBancaria cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        // CuentaBancaria valida estado, monto, saldo y comision.
        cuenta.retirar(monto);
    }
}
