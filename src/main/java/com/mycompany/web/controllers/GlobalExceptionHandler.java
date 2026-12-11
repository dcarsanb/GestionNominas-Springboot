package com.mycompany.web.controllers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;

/**
 * Errores de las pantallas: cualquiera de estas excepciones acaba en la plantilla "error".
 * Solo afecta a los controladores de este paquete (la API REST tiene su propio manejador).
 */
@ControllerAdvice(basePackages = "com.mycompany.web.controllers")
public class GlobalExceptionHandler {

    private final Log logger = LogFactory.getLog(getClass());

    @ExceptionHandler(EmpleadoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String noEncontrado(EmpleadoNotFoundException e, Model model) {
        model.addAttribute("mensaje", e.getMessage());
        return "error";
    }

    @ExceptionHandler(DatosNoCorrectosException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datosNoCorrectos(DatosNoCorrectosException e, Model model) {
        model.addAttribute("mensaje", e.getMessage());
        return "error";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String parametroInvalido(MethodArgumentTypeMismatchException e, Model model) {
        model.addAttribute("mensaje", "El valor '" + e.getValue() + "' no es válido para el parámetro '" + e.getName() + "'.");
        return "error";
    }

    @ExceptionHandler(DataAccessException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String baseDeDatos(DataAccessException e, Model model) {
        logger.error("Error de base de datos", e);
        model.addAttribute("mensaje", "Error de base de datos: " + e.getMostSpecificCause().getMessage());
        return "error";
    }
}