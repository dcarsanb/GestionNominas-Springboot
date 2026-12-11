package com.mycompany.web.rest;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Traduce las excepciones de la API a una respuesta JSON con el código HTTP adecuado.
 * Solo afecta a los controladores de este paquete.
 */
@RestControllerAdvice(basePackages = "com.mycompany.web.rest")
public class ApiExceptionHandler {

    private final Log logger = LogFactory.getLog(getClass());

    @ExceptionHandler(EmpleadoNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> noEncontrado(EmpleadoNotFoundException e, HttpServletRequest request) {
        return respuesta(HttpStatus.NOT_FOUND, e.getMessage(), request, List.of());
    }

    @ExceptionHandler(DatosNoCorrectosException.class)
    public ResponseEntity<ApiErrorResponse> datosNoCorrectos(DatosNoCorrectosException e, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST, e.getMessage(), request, List.of());
    }

    /** El JSON del cuerpo no cumple las validaciones (@Valid). */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> validacion(MethodArgumentNotValidException e, HttpServletRequest request) {
        List<String> detalles = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .toList();
        return respuesta(HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos.", request, detalles);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> jsonIlegible(HttpMessageNotReadableException e, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST, "El cuerpo de la petición no es un JSON válido.", request, List.of());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiErrorResponse> tipoInvalido(MethodArgumentTypeMismatchException e, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST,
                "El valor '" + e.getValue() + "' no es válido para el parámetro '" + e.getName() + "'.", request, List.of());
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiErrorResponse> parametroFaltante(MissingServletRequestParameterException e, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST, "Falta el parámetro '" + e.getParameterName() + "'.", request, List.of());
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiErrorResponse> baseDeDatos(DataAccessException e, HttpServletRequest request) {
        logger.error("Error de base de datos", e);
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR, "Error al acceder a la base de datos.", request, List.of());
    }

    private ResponseEntity<ApiErrorResponse> respuesta(HttpStatus status, String mensaje,
                                                       HttpServletRequest request, List<String> detalles) {
        return ResponseEntity.status(status)
                .body(ApiErrorResponse.of(status, mensaje, request.getRequestURI(), detalles));
    }
}