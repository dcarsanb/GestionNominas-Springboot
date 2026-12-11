package com.mycompany.web.rest;

import com.mycompany.business.entities.Empleado;

/** Respuesta JSON de PUT /api/empleados/{dni}: el empleado guardado y su nuevo sueldo. */
public record EmpleadoActualizadoResponse(Empleado empleado, double sueldo) {
}