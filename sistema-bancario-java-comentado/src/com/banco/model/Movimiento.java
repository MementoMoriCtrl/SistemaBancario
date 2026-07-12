package com.banco.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase de dominio.
 *
 * Representa un movimiento realizado sobre una cuenta bancaria.
 *
 * Ejemplos:
 * - Deposito
 * - Retiro
 * - Transferencia
 * - Bloqueo o activacion de cuenta
 */
public class Movimiento {

    private final TipoMovimiento tipo;
    private final String numeroCuentaOrigen;
    private final String numeroCuentaDestino;
    private final double monto;
    private final LocalDateTime fecha;

    public Movimiento(
            TipoMovimiento tipo,
            String numeroCuentaOrigen,
            String numeroCuentaDestino,
            double monto
    ) {
        this.tipo = tipo;
        this.numeroCuentaOrigen = numeroCuentaOrigen;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.monto = monto;

        // Se registra automaticamente la fecha y hora del movimiento.
        this.fecha = LocalDateTime.now();
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public String getNumeroCuentaOrigen() {
        return numeroCuentaOrigen;
    }

    public String getNumeroCuentaDestino() {
        return numeroCuentaDestino;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "Movimiento{" +
                "tipo=" + tipo +
                ", cuentaOrigen='" + numeroCuentaOrigen + '\'' +
                ", cuentaDestino='" + (numeroCuentaDestino == null ? "N/A" : numeroCuentaDestino) + '\'' +
                ", monto=S/ " + String.format("%.2f", monto) +
                ", fecha=" + fecha.format(formatter) +
                '}';
    }
}
