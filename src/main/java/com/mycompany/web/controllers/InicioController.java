package com.mycompany.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Menú principal. */
@Controller
public class InicioController {

    @GetMapping({"/", "/inicio"})
    public String inicio() {
        return "inicio";
    }
}