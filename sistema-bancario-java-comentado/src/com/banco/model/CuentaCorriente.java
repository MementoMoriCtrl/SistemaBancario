package com.banco.model;

import com.banco.strategy.ComisionCuentaCorriente;

public class CuentaCorriente extends CuentaBancaria {

    public CuentaCorriente(String numeroCuenta, Cliente cliente, double saldoInicial) {
        super(numeroCuenta, cliente, saldoInicial, new ComisionCuentaCorriente());
    }

    @Override
    public String getTipoCuenta() {
        return "CUENTA_CORRIENTE";
    }
}
