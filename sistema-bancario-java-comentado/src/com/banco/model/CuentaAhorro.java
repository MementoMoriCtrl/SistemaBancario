package com.banco.model;

import com.banco.strategy.ComisionCuentaAhorro;

/**
 * Cuenta bancaria concreta.
 *
 * Hereda de CuentaBancaria.
 *
 * PATRON STRATEGY:
 * - Usa ComisionCuentaAhorro como estrategia de comision.
 * - En este proyecto, la cuenta de ahorro no cobra comision por retiro.
 */
public class CuentaAhorro extends CuentaBancaria {

    public CuentaAhorro(String numeroCuenta, Cliente cliente, double saldoInicial) {
        super(numeroCuenta, cliente, saldoInicial, new ComisionCuentaAhorro());
    }

    @Override
    public String getTipoCuenta() {
        return "CUENTA_AHORRO";
    }
}
