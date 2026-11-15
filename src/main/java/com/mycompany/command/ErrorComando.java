package com.mycompany.command;

import javax.servlet.http.HttpServletRequest;

/**
 * Comando que se usa cuando la opción pedida no existe o no se ha indicado ninguna.
 */
public class ErrorComando implements Comando {

    private String mensaje;

    public ErrorComando(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String execute(HttpServletRequest request) {
        request.setAttribute("mensaje", mensaje);
        return "error";
    }
}