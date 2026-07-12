package com.banco.observer;

import com.banco.model.Movimiento;

/**
 * PATRON OBSERVER
 *
 * Observador concreto.
 *
 * En este proyecto, muestra la notificacion en consola.
 * En un sistema real podria enviar correo, SMS o notificacion movil.
 */
public class NotificadorConsola implements Notificador {

    @Override
    public void actualizar(Movimiento movimiento) {
        System.out.println("Notificacion: se registro un movimiento -> " + movimiento);
    }
}
