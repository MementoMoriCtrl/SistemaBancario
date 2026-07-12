package com.banco.repository;

import com.banco.model.Cliente;
import com.banco.model.CuentaBancaria;
import com.banco.model.Movimiento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * PATRON SINGLETON
 *
 * Repositorio central del sistema.
 *
 * Responsabilidad:
 * - Guardar clientes, cuentas y movimientos en memoria.
 *
 * Objetivo del patron Singleton:
 * - Garantizar que exista una sola instancia del repositorio durante la ejecucion.
 * - Simular una base de datos simple para el proyecto.
 *
 * Nota:
 * En un sistema real, esta clase podria reemplazarse por una conexion a base de datos.
 */
public class BancoRepository {

    // Instancia unica del repositorio.
    private static BancoRepository instancia;

    // Map permite buscar rapidamente por clave: DNI o numero de cuenta.
    private final Map<String, Cliente> clientes;
    private final Map<String, CuentaBancaria> cuentas;

    // Lista de todos los movimientos realizados.
    private final List<Movimiento> movimientos;

    /**
     * Constructor privado.
     * Esto impide que otras clases creen repositorios con new BancoRepository().
     */
    private BancoRepository() {
        this.clientes = new HashMap<>();
        this.cuentas = new HashMap<>();
        this.movimientos = new ArrayList<>();
    }

    /**
     * PATRON SINGLETON
     *
     * Devuelve la unica instancia del repositorio.
     */
    public static BancoRepository getInstancia() {
        if (instancia == null) {
            instancia = new BancoRepository();
        }
        return instancia;
    }

    public void guardarCliente(Cliente cliente) {
        clientes.put(cliente.getDni(), cliente);
    }

    public Optional<Cliente> buscarClientePorDni(String dni) {
        return Optional.ofNullable(clientes.get(dni));
    }

    public List<Cliente> listarClientes() {
        // Se retorna una copia para proteger la lista interna.
        return new ArrayList<>(clientes.values());
    }

    public void guardarCuenta(CuentaBancaria cuenta) {
        cuentas.put(cuenta.getNumeroCuenta(), cuenta);
    }

    public Optional<CuentaBancaria> buscarCuentaPorNumero(String numeroCuenta) {
        return Optional.ofNullable(cuentas.get(numeroCuenta));
    }

    public List<CuentaBancaria> listarCuentas() {
        return new ArrayList<>(cuentas.values());
    }

    public void guardarMovimiento(Movimiento movimiento) {
        movimientos.add(movimiento);
    }

    public List<Movimiento> listarMovimientosPorCuenta(String numeroCuenta) {
        // Se filtran movimientos donde la cuenta participa como origen o destino.
        return movimientos.stream()
                .filter(m -> numeroCuenta.equals(m.getNumeroCuentaOrigen())
                        || numeroCuenta.equals(m.getNumeroCuentaDestino()))
                .toList();
    }
}
