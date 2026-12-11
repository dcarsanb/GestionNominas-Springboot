package com.mycompany.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;

class NominaTest {

    private final Nomina nomina = new Nomina();

    @Test
    void categoria1Con3Anyos() throws DatosNoCorrectosException {
        Empleado e = new Empleado("David", "12345678Y", "M", 1, 3);
        assertEquals(65000.0, nomina.sueldo(e));
    }

    @Test
    void categoria7Con3Anyos() throws DatosNoCorrectosException {
        Empleado e = new Empleado("Dani", "00000000D", "M", 7, 3);
        assertEquals(185000.0, nomina.sueldo(e));
    }

    @Test
    void categoria3Con5Anyos() throws DatosNoCorrectosException {
        Empleado e = new Empleado("Laura", "33333333L", "F", 3, 5);
        assertEquals(115000.0, nomina.sueldo(e));
    }
}