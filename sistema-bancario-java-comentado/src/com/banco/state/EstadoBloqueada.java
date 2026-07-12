package com.banco.state;

/**
 * PATRON STATE
 *
 * Estado concreto: cuenta bloqueada.
 *
 * Una cuenta bloqueada no permite operaciones bancarias.
 */
public class EstadoBloqueada implements EstadoCuenta {

    @Override
    public void validarOperacion() {
        // Al estar bloqueada, cualquier operacion genera error.
        throw new IllegalStateException("La cuenta esta bloqueada y no permite operaciones");
    }

    @Override
    public String getNombre() {
        return "BLOQUEADA";
    }
}
