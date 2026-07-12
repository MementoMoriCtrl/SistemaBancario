package com.banco.strategy;

/**
 * PATRON STRATEGY
 *
 * Interfaz para calcular comisiones.
 *
 * Objetivo del patron:
 * - Definir una familia de algoritmos.
 * - Permitir intercambiar el calculo de comision segun el tipo de cuenta.
 */
public interface ComisionStrategy {

    /**
     * Calcula la comision de una operacion segun el monto.
     */
    double calcularComision(double monto);
}
