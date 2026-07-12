package com.banco.strategy;

/**
 * PATRON STRATEGY
 *
 * Estrategia concreta para cuentas de ahorro.
 *
 * Regla del proyecto:
 * - La cuenta de ahorro no cobra comision por retiro.
 */
public class ComisionCuentaAhorro implements ComisionStrategy {

    @Override
    public double calcularComision(double monto) {
        return 0.0;
    }
}
