package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.model.Empleado;
import com.mycompany.service.EmpleadoService;

/** Comando: carga un empleado y muestra el formulario para modificarlo. */
public class EditarFormaComando implements Comando {

    private EmpleadoService empleadoService = new EmpleadoService();

    @Override
    public String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException {
        String dni = request.getParameter("dni");
        Empleado e = empleadoService.obtener(dni);

        if (e == null) {
            throw new DatosNoCorrectosException("El empleado no existe.");
        }

        request.setAttribute("empleado", e);
        return "editar";
    }
}