package com.banco.model;

import com.banco.state.EstadoActiva;
import com.banco.state.EstadoBloqueada;
import com.banco.state.EstadoCuenta;
import com.banco.strategy.ComisionStrategy;

/**
 * Clase abstracta de dominio.
 *
 * Representa el comportamiento comun de todas las cuentas bancarias.
 *
 * PATRONES USADOS AQUI:
 *
 * 1. STRATEGY:
 *    - El atributo comisionStrategy permite cambiar el calculo de comision
 *      sin modificar esta clase.
 *
 * 2. STATE:
 *    - El atributo estado permite que la cuenta cambie su comportamiento
 *      cuando esta ACTIVA o BLOQUEADA.
 *
 * Principios aplicados:
 * - Herencia: CuentaAhorro y CuentaCorriente heredan de esta clase.
 * - Encapsulamiento: saldo y estado no se modifican directamente desde fuera.
 */
public abstract class CuentaBancaria {

    private final String numeroCuenta;
    private final Cliente cliente;

    // PATRON STRATEGY: define como se calcula la comision de retiro.
    private final ComisionStrategy comisionStrategy;

    // PATRON STATE: define si la cuenta permite o no operaciones.
    private EstadoCuenta estado;

    // protected permite que las subclases accedan al saldo si fuera necesario,
    // pero sigue evitando acceso directo desde clases externas.
    protected double saldo;

    protected CuentaBancaria(
            String numeroCuenta,
            Cliente cliente,
            double saldoInicial,
            ComisionStrategy comisionStrategy
    ) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("El numero de cuenta no puede estar vacio");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        if (comisionStrategy == null) {
            throw new IllegalArgumentException("La estrategia de comision es obligatoria");
        }

        this.numeroCuenta = numeroCuenta;
        this.cliente = cliente;
        this.saldo = saldoInicial;
        this.comisionStrategy = comisionStrategy;

        // Toda cuenta inicia activa por defecto.
        this.estado = new EstadoActiva();
    }

    /**
     * Deposita dinero en la cuenta.
     */
    public void depositar(double monto) {
        // PATRON STATE: el estado decide si la operacion esta permitida.
        estado.validarOperacion();

        validarMonto(monto);
        saldo += monto;
    }

    /**
     * Retira dinero de la cuenta.
     */
    public void retirar(double monto) {
        // Si la cuenta esta bloqueada, aqui se lanzara una excepcion.
        estado.validarOperacion();

        validarMonto(monto);

        // PATRON STRATEGY: la comision depende del tipo de cuenta.
        double comision = comisionStrategy.calcularComision(monto);
        double total = monto + comision;

        if (total > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        saldo -= total;
    }

    /**
     * Cambia el estado de la cuenta a bloqueada.
     */
    public void bloquear() {
        // PATRON STATE: se cambia el objeto estado, no se usa un if grande.
        this.estado = new EstadoBloqueada();
    }

    /**
     * Cambia el estado de la cuenta a activa.
     */
    public void activar() {
        this.estado = new EstadoActiva();
    }

    private void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getEstado() {
        return estado.getNombre();
    }

    /**
     * Metodo abstracto.
     * Cada tipo de cuenta debe indicar su propio nombre.
     */
    public abstract String getTipoCuenta();

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", cliente=" + cliente.getNombreCompleto() +
                ", tipo=" + getTipoCuenta() +
                ", estado=" + getEstado() +
                ", saldo=" + saldo +
                '}';
    }
}
