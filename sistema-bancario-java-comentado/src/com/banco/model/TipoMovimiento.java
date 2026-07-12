package com.banco.model;

/**
 * Enumeracion de tipos de movimiento.
 *
 * Buena practica:
 * - Usar enum evita errores por escribir textos sueltos como "deposito" o "retiro".
 * - Centraliza los tipos validos de operaciones del sistema.
 */
public enum TipoMovimiento {
    DEPOSITO,
    RETIRO,
    TRANSFERENCIA,
    BLOQUEO_CUENTA,
    ACTIVACION_CUENTA
}
