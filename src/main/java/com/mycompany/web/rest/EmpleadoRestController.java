package com.mycompany.web.rest;

import java.util.List;
import java.util.Locale;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;
import com.mycompany.business.services.EmpleadoService;

import jakarta.validation.Valid;

/**
 * API REST. Recurso: /api/empleados. Usa el MISMO EmpleadoService que las pantallas;
 * la diferencia es que aquí la respuesta es JSON (conversión automática con Jackson) y lleva un código HTTP.
 */
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    private final EmpleadoService empleadoService;

    public EmpleadoRestController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    /** GET /api/empleados  (todos)  ·  GET /api/empleados?nombre=Da&sexo=M&categoria=1 (filtrados) */
    @GetMapping
    public ResponseEntity<List<Empleado>> listar(@RequestParam(name = "nombre", required = false) String nombre,
                                                 @RequestParam(name = "dni", required = false) String dni,
                                                 @RequestParam(name = "sexo", required = false) String sexo,
                                                 @RequestParam(name = "categoria", required = false) Integer categoria,
                                                 @RequestParam(name = "anyos", required = false) Integer anyos) {
        return ResponseEntity.ok(empleadoService.buscar(nombre, dni, sexo, categoria, anyos));
    }

    /** GET /api/empleados/12345678Y  ->  200 con el empleado, o 404 */
    @GetMapping("/{dni}")
    public ResponseEntity<Empleado> obtener(@PathVariable("dni") String dni) throws EmpleadoNotFoundException {
        return ResponseEntity.ok(empleadoService.obtener(dni.trim().toUpperCase(Locale.ROOT)));
    }

    /** GET /api/empleados/12345678Y/salario  ->  recurso anidado */
    @GetMapping("/{dni}/salario")
    public ResponseEntity<SalarioResponse> salario(@PathVariable("dni") String dni) throws EmpleadoNotFoundException {
        String dniNormalizado = dni.trim().toUpperCase(Locale.ROOT);
        return ResponseEntity.ok(new SalarioResponse(dniNormalizado, empleadoService.consultarSalario(dniNormalizado)));
    }

    /**
     * PUT /api/empleados/12345678Y  con el JSON del empleado en el cuerpo.
     * Valida el cuerpo (@Valid), guarda y recalcula la nómina. El DNI manda el de la URL.
     */
    @PutMapping("/{dni}")
    public ResponseEntity<EmpleadoActualizadoResponse> actualizar(@PathVariable("dni") String dni,
                                                                  @Valid @RequestBody Empleado empleado)
            throws DatosNoCorrectosException {
        empleado.setDni(dni.trim().toUpperCase(Locale.ROOT));
        empleado.setNombre(empleado.getNombre().trim());
        double sueldo = empleadoService.editar(empleado);
        return ResponseEntity.ok(new EmpleadoActualizadoResponse(empleado, sueldo));
    }
}