package com.mycompany.web.controllers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mycompany.business.exceptions.DatosNoCorrectosException;

/**
 * Gestión centralizada de errores. Sustituye a los try/catch del antiguo FrontController
 * (y a ErrorComando): cualquier excepción de un controlador acaba en la vista "error".
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    protected final Log logger = LogFactory.getLog(getClass());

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