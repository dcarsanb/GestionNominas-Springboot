package com.mycompany.web.rest;

/** Respuesta JSON de GET /api/empleados/{dni}/salario */
public record SalarioResponse(String dni, double sueldo) {
}