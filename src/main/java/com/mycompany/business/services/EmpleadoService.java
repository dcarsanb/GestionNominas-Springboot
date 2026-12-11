package com.mycompany.business.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.entities.NominaEmpleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;
import com.mycompany.business.repositories.EmpleadoRepository;
import com.mycompany.business.repositories.NominaRepository;

/**
 * Capa de servicio: aquí está la lógica de negocio. Lo usan tanto el controlador MVC (Thymeleaf)
 * como el controlador REST (JSON), así que la lógica no se duplica.
 * Las dependencias se reciben por constructor (la forma recomendada en el tema).
 */
@Service
@Transactional(readOnly = true)
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final NominaRepository nominaRepository;
    private final Nomina nomina;

    public EmpleadoService(EmpleadoRepository empleadoRepository, NominaRepository nominaRepository, Nomina nomina) {
        this.empleadoRepository = empleadoRepository;
        this.nominaRepository = nominaRepository;
        this.nomina = nomina;
    }

    public List<Empleado> listar() {
        return empleadoRepository.findAllByOrderByNombreAsc();
    }

    public Empleado obtener(String dni) throws EmpleadoNotFoundException {
        return empleadoRepository.findById(dni)
                .orElseThrow(() -> new EmpleadoNotFoundException("No existe ningún empleado con el DNI " + dni + "."));
    }

    public double consultarSalario(String dni) throws EmpleadoNotFoundException {
        return nominaRepository.findById(dni)
                .map(NominaEmpleado::getSueldo)
                .orElseThrow(() -> new EmpleadoNotFoundException("No existe ninguna nómina para el DNI " + dni + "."));
    }

    /** Busca empleados. Los campos que vienen vacíos o a null no filtran. */
    public List<Empleado> buscar(String nombre, String dni, String sexo, Integer categoria, Integer anyos) {
        return empleadoRepository.buscar(
                limpiar(nombre),
                limpiar(dni).toUpperCase(),
                (sexo == null || sexo.isBlank()) ? null : sexo.trim().toUpperCase(),
                categoria,
                anyos);
    }

    /**
     * Guarda los cambios del empleado y recalcula su sueldo. Las dos operaciones van en la misma
     * transacción: si falla una, se deshace la otra.
     * @return el nuevo sueldo
     */
    @Transactional(rollbackFor = Exception.class)
    public double editar(Empleado e) throws DatosNoCorrectosException {
        if (e.getCategoria() < 1 || e.getCategoria() > 10) {
            throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
        }
        if (!empleadoRepository.existsById(e.getDni())) {
            throw new EmpleadoNotFoundException("No existe ningún empleado con el DNI " + e.getDni() + ".");
        }

        double sueldo = nomina.sueldo(e);

        empleadoRepository.save(e);
        nominaRepository.save(new NominaEmpleado(e.getDni(), sueldo));
        return sueldo;
    }

    private String limpiar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}