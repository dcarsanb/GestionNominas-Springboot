package com.mycompany.web.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mycompany.business.exceptions.DatosNoCorrectosException;

/**
 * Gestión centralizada de errores de las pantallas web (vistas Thymeleaf).
 * Está limitada a este paquete para que más adelante no interfiera con la API REST.
 * Cualquier excepción de un controlador acaba en la vista "error".
 */
@ControllerAdvice(basePackages = "com.mycompany.web.controllers")
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DatosNoCorrectosException.class)
    public String datosNoCorrectos(DatosNoCorrectosException e, Model model) {
        model.addAttribute("mensaje", e.getMessage());
        return "error";
    }

    @ExceptionHandler(DataAccessException.class)
    public String baseDeDatos(DataAccessException e, Model model) {
        logger.error("Error de base de datos", e);
        model.addAttribute("mensaje", "Error de base de datos: " + e.getMostSpecificCause().getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String inesperado(Exception e, Model model) {
        logger.error("Error inesperado", e);
        model.addAttribute("mensaje", "Error inesperado: " + e.getMessage());
        return "error";
    }
}