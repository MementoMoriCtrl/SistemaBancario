package com.banco.ui;

import com.banco.model.CuentaBancaria;
import com.banco.service.BancoService;

import java.util.Scanner;

/**
 * Clase de interfaz de usuario por consola.
 *
 * Responsabilidad:
 * - Mostrar opciones al usuario.
 * - Leer datos desde teclado.
 * - Llamar a BancoService para ejecutar operaciones.
 */

public class MenuConsola {

    private final BancoService bancoService;
    private final Scanner scanner;

    public MenuConsola() {
        this.bancoService = new BancoService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia el ciclo principal del sistema.
     */
    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                ejecutarOpcion(opcion);
            } catch (RuntimeException e) {
                // Captura errores de negocio, por ejemplo saldo insuficiente o cuenta bloqueada.
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n===== SISTEMA BANCARIO =====");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Crear cuenta");
        System.out.println("3. Depositar");
        System.out.println("4. Retirar");
        System.out.println("5. Transferir");
        System.out.println("6. Consultar saldo");
        System.out.println("7. Ver movimientos de cuenta");
        System.out.println("8. Listar clientes");
        System.out.println("9. Listar cuentas");
        System.out.println("10. Bloquear cuenta");
        System.out.println("11. Activar cuenta");
        System.out.println("0. Salir");
    }

    private void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarCliente();
            case 2 -> crearCuenta();
            case 3 -> depositar();
            case 4 -> retirar();
            case 5 -> transferir();
            case 6 -> consultarSaldo();
            case 7 -> verMovimientos();
            case 8 -> listarClientes();
            case 9 -> listarCuentas();
            case 10 -> bloquearCuenta();
            case 11 -> activarCuenta();
            case 0 -> System.out.println("Sistema finalizado.");
            default -> System.out.println("Opcion no valida.");
        }
    }

    private void registrarCliente() {
        String dni = leerTexto("DNI: ");
        String nombres = leerTexto("Nombres: ");
        String apellidos = leerTexto("Apellidos: ");

        bancoService.registrarCliente(dni, nombres, apellidos);
        System.out.println("Cliente registrado correctamente.");
    }

    private void crearCuenta() {
        String tipo = leerTexto("Tipo de cuenta (AHORRO/CORRIENTE): ");
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        String dniCliente = leerTexto("DNI del cliente: ");
        double saldoInicial = leerDouble("Saldo inicial: ");

        CuentaBancaria cuenta = bancoService.crearCuenta(tipo, numeroCuenta, dniCliente, saldoInicial);
        System.out.println("Cuenta creada correctamente: " + cuenta);
    }

    private void depositar() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        double monto = leerDouble("Monto a depositar: ");

        bancoService.depositar(numeroCuenta, monto);
        System.out.println("Deposito realizado correctamente.");
    }

    private void retirar() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        double monto = leerDouble("Monto a retirar: ");

        bancoService.retirar(numeroCuenta, monto);
        System.out.println("Retiro realizado correctamente.");
    }

    private void transferir() {
        String origen = leerTexto("Cuenta origen: ");
        String destino = leerTexto("Cuenta destino: ");
        double monto = leerDouble("Monto a transferir: ");

        bancoService.transferir(origen, destino, monto);
        System.out.println("Transferencia realizada correctamente.");
    }

    private void consultarSaldo() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        double saldo = bancoService.consultarSaldo(numeroCuenta);
        System.out.println("Saldo actual: S/ " + String.format("%.2f", saldo));
    }

    private void verMovimientos() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        bancoService.consultarMovimientos(numeroCuenta)
                .forEach(System.out::println);
    }

    private void listarClientes() {
        bancoService.listarClientes().forEach(System.out::println);
    }

    private void listarCuentas() {
        bancoService.listarCuentas().forEach(System.out::println);
    }

    private void bloquearCuenta() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        bancoService.bloquearCuenta(numeroCuenta);
        System.out.println("Cuenta bloqueada correctamente.");
    }

    private void activarCuenta() {
        String numeroCuenta = leerTexto("Numero de cuenta: ");
        bancoService.activarCuenta(numeroCuenta);
        System.out.println("Cuenta activada correctamente.");
    }

    /**
     * Lee texto desde consola.
     */
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    /**
     * Lee un numero entero y repite la pregunta si el usuario escribe un valor invalido.
     */
    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    /**
     * Lee un numero decimal y repite la pregunta si el usuario escribe un valor invalido.
     */
    private double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero decimal valido.");
            }
        }
    }
}
