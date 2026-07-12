package com.banco.state;

/**
 * PATRON STATE
 *
 * Estado concreto: cuenta activa.
 *
 * Una cuenta activa permite depositos, retiros y transferencias.
 */
public class EstadoActiva implements EstadoCuenta {

    @Override
    public void validarOperacion() {
        // No se lanza error porque la cuenta activa permite operaciones.
    }

    @Override
    public String getNombre() {
        return "ACTIVA";
    }
}
