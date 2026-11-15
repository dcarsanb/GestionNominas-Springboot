package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.service.EmpleadoService;

/** Comando: busca empleados con los datos del formulario de búsqueda. */
public class BuscarComando implements Comando {

    private EmpleadoService empleadoService = new EmpleadoService();

    @Override
    public String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException {
        String nombre = request.getParameter("nombre").trim();
        String dni = request.getParameter("dni").trim().toUpperCase();
        String sexo = request.getParameter("sexo");
        String categoria = request.getParameter("categoria").trim();
        String anyos = request.getParameter("anyos").trim();

        request.setAttribute("lista", empleadoService.buscar(nombre, dni, sexo, categoria, anyos));
        return "resultados";
    }
}