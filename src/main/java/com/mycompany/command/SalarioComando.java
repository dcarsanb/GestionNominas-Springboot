package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.service.EmpleadoService;

/** Comando: consulta el salario de un empleado a partir de su DNI. */
public class SalarioComando implements Comando {

    private EmpleadoService empleadoService = new EmpleadoService();

    @Override
    public String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException {
        String dni = request.getParameter("dni").trim().toUpperCase();
        double sueldo = empleadoService.consultarSalario(dni);

        if (sueldo == -1) {
            throw new DatosNoCorrectosException("No existe ninguna nómina para el DNI " + dni + ".");
        }

        request.setAttribute("dni", dni);
        request.setAttribute("sueldo", sueldo);
        return "mostrarSalario";
    }
}