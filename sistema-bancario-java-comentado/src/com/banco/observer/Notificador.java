package com.banco.observer;

import com.banco.model.Movimiento;

/**
 * PATRON OBSERVER
 *
 * Interfaz para los observadores que desean recibir notificaciones.
 *
 * Objetivo del patron:
 * - Permitir que varios objetos reaccionen cuando ocurre un movimiento.
 * - Desacoplar la generacion del movimiento de la forma de notificar.
 */
public interface Notificador {

    /**
     * Metodo que se ejecuta cuando ocurre un movimiento bancario.
     */
    void actualizar(Movimiento movimiento);
}
