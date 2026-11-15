package com.mycompany.command;

import javax.servlet.http.HttpServletRequest;

/**
 * Comando para las pantallas que solo muestran una página sin hacer nada más
 * (los formularios de buscar y de consultar salario).
 */
public class MostrarVistaComando implements Comando {

    private String vista;

    public MostrarVistaComando(String vista) {
        this.vista = vista;
    }

    @Override
    public String execute(HttpServletRequest request) {
        return vista;
    }
}