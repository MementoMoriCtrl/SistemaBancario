package com.banco.model;

/**
 * Clase de dominio.
 *
 * Representa a un cliente del banco.
 *
 * Buena practica:
 * - Sus atributos son privados.
 * - El DNI es final porque no deberia cambiar luego de crear el cliente.
 * - Se validan datos obligatorios en el constructor.
 */
public class Cliente {

    private final String dni;
    private final String nombres;
    private final String apellidos;

    public Cliente(String dni, String nombres, String apellidos) {
        // Validaciones basicas para evitar objetos incompletos o invalidos.
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI no puede estar vacio");
        }
        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("Los nombres no pueden estar vacios");
        }
        if (apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("Los apellidos no pueden estar vacios");
        }

        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    /**
     * Metodo util para mostrar el nombre completo del cliente.
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "dni='" + dni + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                '}';
    }
}
