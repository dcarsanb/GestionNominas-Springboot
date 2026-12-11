package com.mycompany.business.exceptions;

/**
 * Se lanza cuando no existe el empleado (o su nómina). En la API REST se traduce en un 404.
 * Hereda de DatosNoCorrectosException, igual que ProductNotFoundException hereda de ProductException en el tema.
 */
public class EmpleadoNotFoundException extends DatosNoCorrectosException {

    private static final long serialVersionUID = 1L;

    public EmpleadoNotFoundException(String message) {
        super(message);
    }
}