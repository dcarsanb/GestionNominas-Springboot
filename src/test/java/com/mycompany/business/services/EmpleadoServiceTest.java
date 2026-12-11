package com.mycompany.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.entities.NominaEmpleado;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;
import com.mycompany.business.repositories.EmpleadoRepository;
import com.mycompany.business.repositories.NominaRepository;

/** Se prueba el servicio aislado: los repositorios son simulados (mocks), no hace falta base de datos. */
@ExtendWith(MockitoExtension.class)
class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private NominaRepository nominaRepository;

    private EmpleadoService service;

    @BeforeEach
    void setUp() {
        service = new EmpleadoService(empleadoRepository, nominaRepository, new Nomina());
    }

    @Test
    void editarGuardaElEmpleadoYSuNomina() throws Exception {
        Empleado e = new Empleado("David", "12345678Y", "M", 1, 3);
        when(empleadoRepository.existsById("12345678Y")).thenReturn(true);

        double sueldo = service.editar(e);

        assertEquals(65000.0, sueldo);
        verify(empleadoRepository).save(e);
        verify(nominaRepository).save(any(NominaEmpleado.class));
    }

    @Test
    void editarLanzaExcepcionSiElEmpleadoNoExiste() throws Exception {
        Empleado e = new Empleado("David", "12345678Y", "M", 1, 3);
        when(empleadoRepository.existsById("12345678Y")).thenReturn(false);

        assertThrows(EmpleadoNotFoundException.class, () -> service.editar(e));
        verify(empleadoRepository, never()).save(any());
    }

    @Test
    void consultarSalarioSinNominaLanzaExcepcion() {
        when(nominaRepository.findById("99999999Z")).thenReturn(Optional.empty());

        assertThrows(EmpleadoNotFoundException.class, () -> service.consultarSalario("99999999Z"));
    }
}