package com.mycompany.service;

import java.sql.SQLException;
import java.util.List;

import com.mycompany.dao.EmpleadoDAO;
import com.mycompany.model.DatosNoCorrectosException;
import com.mycompany.model.Empleado;
import com.mycompany.model.Nomina;

/**
 * Capa de servicio (Service Layer): está entre los comandos y el DAO.
 * Los comandos solo hablan con esta clase y nunca con el DAO directamente.
 * Aquí está la lógica de negocio, por ejemplo el cálculo del sueldo.
 */
public class EmpleadoService {

    private EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    public List<Empleado> listar() throws SQLException, DatosNoCorrectosException {
        return empleadoDAO.obtenerEmpleados();
    }

    public Empleado obtener(String dni) throws SQLException, DatosNoCorrectosException {
        return empleadoDAO.obtenerEmpleado(dni);
    }

    public double consultarSalario(String dni) throws SQLException {
        return empleadoDAO.obtenerSalario(dni);
    }

    public List<Empleado> buscar(String nombre, String dni, String sexo, String categoria, String anyos)
            throws SQLException, DatosNoCorrectosException {
        return empleadoDAO.buscar(nombre, dni, sexo, categoria, anyos);
    }

    public double editar(Empleado e) throws SQLException {
        Nomina nomina = new Nomina();
        double sueldo = nomina.sueldo(e);
        empleadoDAO.editar(e, sueldo);
        return sueldo;
    }
}