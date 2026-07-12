package com.banco.factory;

import com.banco.model.Cliente;
import com.banco.model.CuentaAhorro;
import com.banco.model.CuentaBancaria;
import com.banco.model.CuentaCorriente;

/**
 * PATRON FACTORY METHOD / SIMPLE FACTORY
 *
 * Esta clase centraliza la creacion de cuentas bancarias.
 *
 * Beneficio:
 * - Evita crear cuentas con new CuentaAhorro() o new CuentaCorriente() en todo el sistema.
 * - Si se agrega una nueva cuenta, por ejemplo CuentaSueldo, se modifica aqui.
 *
 * Principio aplicado:
 * - Bajo acoplamiento: BancoService no necesita conocer todos los constructores concretos.
 */
public class CuentaFactory {

    /**
     * Crea una cuenta bancaria segun el tipo indicado.
     *
     * @param tipo Tipo de cuenta: AHORRO o CORRIENTE.
     * @param numeroCuenta Numero unico de la cuenta.
     * @param cliente Cliente titular.
     * @param saldoInicial Saldo inicial de la cuenta.
     * @return CuentaBancaria creada.
     */
    public CuentaBancaria crearCuenta(
            String tipo,
            String numeroCuenta,
            Cliente cliente,
            double saldoInicial
    ) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de cuenta es obligatorio");
        }

        // switch moderno de Java. Segun el tipo, retorna una subclase concreta.
        return switch (tipo.trim().toUpperCase()) {
            case "AHORRO" -> new CuentaAhorro(numeroCuenta, cliente, saldoInicial);
            case "CORRIENTE" -> new CuentaCorriente(numeroCuenta, cliente, saldoInicial);
            default -> throw new IllegalArgumentException("Tipo de cuenta no valido: " + tipo);
        };
    }
}
