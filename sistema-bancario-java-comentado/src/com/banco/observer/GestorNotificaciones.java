package com.banco.observer;

import com.banco.model.Movimiento;

import java.util.ArrayList;
import java.util.List;

/**
 * PATRON OBSERVER
 *
 * Sujeto u observable.
 *
 * Responsabilidad:
 * - Mantener una lista de observadores.
 * - Notificar a todos cuando se registra un movimiento.
 */
public class GestorNotificaciones {

    // Lista de observadores registrados.
    private final List<Notificador> notificadores = new ArrayList<>();

    /**
     * Agrega un nuevo observador.
     */
    public void agregarNotificador(Notificador notificador) {
        notificadores.add(notificador);
    }

    /**
     * Notifica a todos los observadores registrados.
     */
    public void notificarTodos(Movimiento movimiento) {
        for (Notificador notificador : notificadores) {
            notificador.actualizar(movimiento);
        }
    }
}
