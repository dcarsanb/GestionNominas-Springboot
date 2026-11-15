package com.mycompany.command;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.model.Empleado;
import com.mycompany.service.EmpleadoService;

/** Comando: guarda los cambios de un empleado y recalcula su sueldo. */
public class EditarCommando implements Comando {

    private EmpleadoService empleadoService = new EmpleadoService();

    @Override
    public String execute(HttpServletRequest request) throws SQLException, DatosNoCorrectosException {
        String nombre = request.getParameter("nombre").trim();
        String dni = request.getParameter("dni");
        String sexo = request.getParameter("sexo");
        int categoria;
        int anyos;

        try {
            categoria = Integer.parseInt(request.getParameter("categoria"));
            anyos = Integer.parseInt(request.getParameter("anyos"));
        } catch (NumberFormatException ex) {
            throw new DatosNoCorrectosException("Categoría y años deben ser números enteros.");
        }

        Empleado e = new Empleado(nombre, dni, sexo, categoria, anyos);
        double sueldo = empleadoService.editar(e);

        request.setAttribute("mensaje", "Empleado " + nombre
                + " actualizado. Nuevo sueldo calculado: " + sueldo + " €.");
        return "mensaje";
    }
}