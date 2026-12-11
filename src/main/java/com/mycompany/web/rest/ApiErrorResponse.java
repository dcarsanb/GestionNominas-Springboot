package com.mycompany.web.rest;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;

/** Formato de los errores que devuelve la API en JSON. */
public record ApiErrorResponse(int status, String error, String message, String path,
                               String timestamp, List<String> detalles) {

    public static ApiErrorResponse of(HttpStatus status, String message, String path, List<String> detalles) {
        return new ApiErrorResponse(status.value(), status.getReasonPhrase(), message, path,
                LocalDateTime.now().toString(), detalles);
    }
}