package com.mycompany.web.rest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;
import com.mycompany.business.services.EmpleadoService;

/**
 * Prueba la API REST sin arrancar el servidor ni la base de datos: el servicio es un mock,
 * y se comprueba el JSON y el código HTTP de cada respuesta (lo mismo que hace la colección de Postman).
 */
class EmpleadoRestControllerTest {

    private EmpleadoService service;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        service = mock(EmpleadoService.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new EmpleadoRestController(service))
                .setControllerAdvice(new ApiExceptionHandler())
                .build();
    }

    @Test
    void listarDevuelveJsonConLosEmpleados() throws Exception {
        Empleado david = new Empleado("David", "12345678Y", "M", 1, 3);
        when(service.buscar(null, null, null, null, null)).thenReturn(List.of(david));

        mockMvc.perform(get("/api/empleados"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].dni").value("12345678Y"))
                .andExpect(jsonPath("$[0].nombre").value("David"))
                .andExpect(jsonPath("$[0].categoria").value(1));
    }

    @Test
    void salarioDevuelveDniYSueldo() throws Exception {
        when(service.consultarSalario("12345678Y")).thenReturn(65000.0);

        mockMvc.perform(get("/api/empleados/12345678Y/salario"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dni").value("12345678Y"))
                .andExpect(jsonPath("$.sueldo").value(65000.0));
    }

    @Test
    void empleadoInexistenteDevuelve404ConJsonDeError() throws Exception {
        when(service.obtener("99999999Z")).thenThrow(new EmpleadoNotFoundException("No existe"));

        mockMvc.perform(get("/api/empleados/99999999Z"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("No existe"))
                .andExpect(jsonPath("$.path").value("/api/empleados/99999999Z"));
    }

    @Test
    void actualizarDevuelveElEmpleadoYElNuevoSueldo() throws Exception {
        when(service.editar(any(Empleado.class))).thenReturn(85000.0);

        mockMvc.perform(put("/api/empleados/12345678Y")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"David\",\"sexo\":\"M\",\"categoria\":2,\"anyos\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empleado.dni").value("12345678Y"))
                .andExpect(jsonPath("$.empleado.categoria").value(2))
                .andExpect(jsonPath("$.sueldo").value(85000.0));
    }

    @Test
    void actualizarConDatosInvalidosDevuelve400ConDetalle() throws Exception {
        mockMvc.perform(put("/api/empleados/12345678Y")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"\",\"sexo\":\"X\",\"categoria\":15,\"anyos\":-1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detalles").isArray());
    }

    @Test
    void jsonMalFormadoDevuelve400() throws Exception {
        mockMvc.perform(put("/api/empleados/12345678Y")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"nombre\": "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}