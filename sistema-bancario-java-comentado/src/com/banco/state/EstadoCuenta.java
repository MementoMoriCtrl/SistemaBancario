package com.banco.state;

/**
 * PATRON STATE
 *
 * Interfaz que representa el estado de una cuenta bancaria.
 *
 * Objetivo del patron:
 * - Permitir que una cuenta cambie su comportamiento segun su estado.
 * - Evitar condicionales repetidos como if (estado.equals("BLOQUEADA")).
 */
public interface EstadoCuenta {

    /**
     * Valida si la cuenta puede realizar una operacion.
     */
    void validarOperacion();

    /**
     * Devuelve el nombre del estado actual.
     */
    String getNombre();
}
