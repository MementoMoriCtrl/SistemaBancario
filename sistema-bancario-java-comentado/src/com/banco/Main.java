package com.banco;

import com.banco.ui.MenuConsola;

/**
 * Clase principal del proyecto.
 *
 * Responsabilidad:
 * - Iniciar la aplicacion de consola.
 * - Mantener el punto de entrada separado de la logica del negocio.
 *
 * Buena practica:
 * - Main no contiene reglas bancarias. Solo arranca el menu.
 */
public class Main {

    public static void main(String[] args) {
        // Se crea el menu de consola y se inicia el flujo interactivo del sistema.
        MenuConsola menu = new MenuConsola();
        menu.iniciar();
    }
}
