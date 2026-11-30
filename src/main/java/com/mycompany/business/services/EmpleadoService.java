package com.mycompany.business.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.entities.NominaEmpleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.repositories.EmpleadoRepository;
import com.mycompany.business.repositories.NominaRepository;

/**
 * Capa de servicio (Service Layer): está entre los controladores y los repositorios.
 * Los controladores solo hablan con esta clase y nunca con los repositorios directamente.
 * Aquí está la lógica de negocio, por ejemplo el cálculo del sueldo.
 */
@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private NominaRepository nominaRepository;

    @Transactional(readOnly = true)
    public List<Empleado> listar() {
        return empleadoRepository.findAllByOrderByNombreAsc();
    }

    /** @return el empleado, o null si no existe */
    @Transactional(readOnly = true)
    public Empleado obtener(String dni) {
        return empleadoRepository.findById(dni).orElse(null);
    }

    /** @return el sueldo guardado en la tabla nominas, o -1 si no hay nómina para ese DNI */
    @Transactional(readOnly = true)
    public double consultarSalario(String dni) {
        return nominaRepository.findById(dni).map(NominaEmpleado::getSueldo).orElse(-1.0);
    }

    /**
     * Busca empleados. Los campos vacíos no filtran.
     * @throws DatosNoCorrectosException si categoría o años no son números enteros
     */
    @Transactional(readOnly = true)
    public List<Empleado> buscar(String nombre, String dni, String sexo, String categoria, String anyos)
            throws DatosNoCorrectosException {
        return empleadoRepository.buscar(nombre, dni,
                sexo.isEmpty() ? null : sexo,
                aEntero(categoria, "La categoría"),
                aEntero(anyos, "Los años trabajados"));
    }

    /**
     * Guarda los cambios del empleado y recalcula su sueldo.
     * Las dos operaciones van en la misma transacción: si falla una, se deshace la otra
     * (lo que antes se hacía a mano con setAutoCommit(false), commit() y rollback()).
     * @return el nuevo sueldo
     * @throws DatosNoCorrectosException si el empleado no existe o sus datos no son válidos
     */
    @Transactional(rollbackFor = Exception.class)
    public double editar(Empleado e) throws DatosNoCorrectosException {
        if (e.getCategoria() < 1 || e.getCategoria() > 10) {
            throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
        }
        if (!empleadoRepository.existsById(e.getDni())) {
            throw new DatosNoCorrectosException("El empleado no existe.");
        }

        Nomina nomina = new Nomina();
        double sueldo = nomina.sueldo(e);

        empleadoRepository.save(e);
        nominaRepository.save(new NominaEmpleado(e.getDni(), sueldo));
        return sueldo;
    }

    /** Convierte un texto a Integer; si está vacío devuelve null (ese campo no filtra). */
    private Integer aEntero(String valor, String campo) throws DatosNoCorrectosException {
        if (valor == null || valor.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(valor);
        } catch (NumberFormatException ex) {
            throw new DatosNoCorrectosException(campo + " debe ser un número entero.");
        }
    }
}