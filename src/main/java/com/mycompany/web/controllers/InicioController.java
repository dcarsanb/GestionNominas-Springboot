package com.mycompany.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/** Muestra el menú principal (antes era el index.html) y la página de error. */
@Controller
public class InicioController {

    @GetMapping("/inicio.htm")
    public String inicio() {
        return "inicio";
    }

    /**
     * Destino de las páginas de error 404 y 500 declaradas en web.xml.
     * Pasa por Spring (y no directamente a la JSP) para que funcionen los textos de Messages.properties.
     */
    @RequestMapping("/error.htm")
    public String error() {
        return "error";
    }
}