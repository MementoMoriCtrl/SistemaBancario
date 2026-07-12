package com.banco.strategy;

/**
 * PATRON STRATEGY
 *
 * Estrategia concreta para cuentas corrientes.
 *
 * Regla del proyecto:
 * - La cuenta corriente cobra 1% de comision por retiro.
 */
public class ComisionCuentaCorriente implements ComisionStrategy {

    @Override
    public double calcularComision(double monto) {
        return monto * 0.01;
    }
}
