package com.banco.command;

import com.banco.model.CuentaBancaria;

/**
 * PATRON COMMAND
 *
 * Comando concreto para realizar un deposito.
 *
 * Responsabilidad:
 * - Guardar la cuenta y el monto.
 * - Ejecutar el deposito cuando BancoService lo solicite.
 */
public class DepositoCommand implements OperacionCommand {

    // Cuenta sobre la cual se realizara el deposito.
    private final CuentaBancaria cuenta;

    // Monto que sera depositado.
    private final double monto;

    public DepositoCommand(CuentaBancaria cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        // La logica real del deposito pertenece a CuentaBancaria.
        // El comando solo encapsula la orden.
        cuenta.depositar(monto);
    }
}
