package com.mycompany.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Muestra el menú principal. La raíz "/" y "/inicio.htm" llevan a la misma vista. */
@Controller
public class InicioController {

    @GetMapping({"/", "/inicio.htm"})
    public String inicio() {
        return "inicio";
    }
}