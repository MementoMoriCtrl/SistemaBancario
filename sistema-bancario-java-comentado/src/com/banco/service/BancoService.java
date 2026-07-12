package com.banco.service;

import com.banco.command.DepositoCommand;
import com.banco.command.OperacionCommand;
import com.banco.command.RetiroCommand;
import com.banco.command.TransferenciaCommand;
import com.banco.factory.CuentaFactory;
import com.banco.model.Cliente;
import com.banco.model.CuentaBancaria;
import com.banco.model.Movimiento;
import com.banco.model.TipoMovimiento;
import com.banco.observer.GestorNotificaciones;
import com.banco.observer.NotificadorConsola;
import com.banco.repository.BancoRepository;

import java.util.List;

/**
 * PATRON FACADE
 *
 * Esta clase es la fachada principal del sistema bancario.
 *
 * Responsabilidad:
 * - Exponer operaciones simples para la interfaz de usuario.
 * - Coordinar repository, factory, commands y notificaciones.
 *
 * Beneficio del patron Facade:
 * - MenuConsola no necesita conocer CuentaFactory, BancoRepository,
 *   comandos ni observadores.
 * - Desde fuera se usan metodos simples como registrarCliente(),
 *   crearCuenta(), depositar(), retirar() y transferir().
 */
public class BancoService {

    // PATRON SINGLETON: repositorio unico en memoria.
    private final BancoRepository repository;

    // PATRON FACTORY: encargado de crear cuentas.
    private final CuentaFactory cuentaFactory;

    // PATRON OBSERVER: encargado de notificar movimientos.
    private final GestorNotificaciones gestorNotificaciones;

    public BancoService() {
        this.repository = BancoRepository.getInstancia();
        this.cuentaFactory = new CuentaFactory();
        this.gestorNotificaciones = new GestorNotificaciones();

        // Se registra un observador concreto que imprime notificaciones en consola.
        this.gestorNotificaciones.agregarNotificador(new NotificadorConsola());
    }

    /**
     * Registra un cliente nuevo.
     */
    public Cliente registrarCliente(String dni, String nombres, String apellidos) {
        if (repository.buscarClientePorDni(dni).isPresent()) {
            throw new IllegalArgumentException("Ya existe un cliente con DNI: " + dni);
        }

        Cliente cliente = new Cliente(dni, nombres, apellidos);
        repository.guardarCliente(cliente);
        return cliente;
    }

    /**
     * Crea una cuenta para un cliente existente.
     */
    public CuentaBancaria crearCuenta(
            String tipoCuenta,
            String numeroCuenta,
            String dniCliente,
            double saldoInicial
    ) {
        Cliente cliente = repository.buscarClientePorDni(dniCliente)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        if (repository.buscarCuentaPorNumero(numeroCuenta).isPresent()) {
            throw new IllegalArgumentException("Ya existe una cuenta con numero: " + numeroCuenta);
        }

        // PATRON FACTORY: el servicio delega la creacion de la cuenta.
        CuentaBancaria cuenta = cuentaFactory.crearCuenta(
                tipoCuenta,
                numeroCuenta,
                cliente,
                saldoInicial
        );

        repository.guardarCuenta(cuenta);
        return cuenta;
    }

    /**
     * Realiza un deposito.
     */
    public void depositar(String numeroCuenta, double monto) {
        CuentaBancaria cuenta = obtenerCuenta(numeroCuenta);

        // PATRON COMMAND: la operacion se encapsula como objeto.
        ejecutarOperacion(new DepositoCommand(cuenta, monto));

        registrarMovimiento(new Movimiento(
                TipoMovimiento.DEPOSITO,
                numeroCuenta,
                null,
                monto
        ));
    }

    /**
     * Realiza un retiro.
     */
    public void retirar(String numeroCuenta, double monto) {
        CuentaBancaria cuenta = obtenerCuenta(numeroCuenta);

        // PATRON COMMAND: se ejecuta el comando de retiro.
        ejecutarOperacion(new RetiroCommand(cuenta, monto));

        registrarMovimiento(new Movimiento(
                TipoMovimiento.RETIRO,
                numeroCuenta,
                null,
                monto
        ));
    }

    /**
     * Transfiere dinero entre dos cuentas.
     */
    public void transferir(String numeroCuentaOrigen, String numeroCuentaDestino, double monto) {
        CuentaBancaria cuentaOrigen = obtenerCuenta(numeroCuentaOrigen);
        CuentaBancaria cuentaDestino = obtenerCuenta(numeroCuentaDestino);

        // PATRON COMMAND: se ejecuta una transferencia como objeto independiente.
        ejecutarOperacion(new TransferenciaCommand(cuentaOrigen, cuentaDestino, monto));

        registrarMovimiento(new Movimiento(
                TipoMovimiento.TRANSFERENCIA,
                numeroCuentaOrigen,
                numeroCuentaDestino,
                monto
        ));
    }

    /**
     * Bloquea una cuenta.
     */
    public void bloquearCuenta(String numeroCuenta) {
        CuentaBancaria cuenta = obtenerCuenta(numeroCuenta);

        // PATRON STATE: cambia el estado interno de la cuenta.
        cuenta.bloquear();

        registrarMovimiento(new Movimiento(
                TipoMovimiento.BLOQUEO_CUENTA,
                numeroCuenta,
                null,
                0.0
        ));
    }

    /**
     * Activa una cuenta previamente bloqueada.
     */
    public void activarCuenta(String numeroCuenta) {
        CuentaBancaria cuenta = obtenerCuenta(numeroCuenta);

        // PATRON STATE: cambia el estado interno de la cuenta.
        cuenta.activar();

        registrarMovimiento(new Movimiento(
                TipoMovimiento.ACTIVACION_CUENTA,
                numeroCuenta,
                null,
                0.0
        ));
    }

    public double consultarSaldo(String numeroCuenta) {
        return obtenerCuenta(numeroCuenta).getSaldo();
    }

    public List<Movimiento> consultarMovimientos(String numeroCuenta) {
        obtenerCuenta(numeroCuenta);
        return repository.listarMovimientosPorCuenta(numeroCuenta);
    }

    public List<Cliente> listarClientes() {
        return repository.listarClientes();
    }

    public List<CuentaBancaria> listarCuentas() {
        return repository.listarCuentas();
    }

    /**
     * Metodo privado para reutilizar la busqueda de cuentas.
     */
    private CuentaBancaria obtenerCuenta(String numeroCuenta) {
        return repository.buscarCuentaPorNumero(numeroCuenta)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));
    }

    /**
     * Ejecuta cualquier comando bancario.
     *
     * PATRON COMMAND:
     * - BancoService no necesita saber si el comando deposita, retira o transfiere.
     */
    private void ejecutarOperacion(OperacionCommand operacion) {
        operacion.ejecutar();
    }

    /**
     * Guarda el movimiento y luego notifica a los observadores.
     *
     * PATRON OBSERVER:
     * - Despues de registrar un movimiento, todos los notificadores son avisados.
     */
    private void registrarMovimiento(Movimiento movimiento) {
        repository.guardarMovimiento(movimiento);
        gestorNotificaciones.notificarTodos(movimiento);
    }
}
