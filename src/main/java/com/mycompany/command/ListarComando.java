package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.service.EmpleadoService;

/** Comando: muestra el listado de todos los empleados. */
public class ListarComando implements Comando {

    private EmpleadoService empleadoService = new EmpleadoService();

    @Override
    public String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException {
        request.setAttribute("lista", empleadoService.listar());
        return "listar";
    }
}