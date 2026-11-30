package com.mycompany.web.controllers;

import javax.validation.Valid;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.services.EmpleadoService;

/**
 * Controlador de las pantallas de empleados.
 * Cada método sustituye a uno de los antiguos comandos:
 *   ListarComando                 -> listar()
 *   MostrarVistaComando("buscar") -> buscarForm()
 *   BuscarComando                 -> buscar()
 *   MostrarVistaComando("salario")-> salarioForm()
 *   SalarioComando                -> salario()
 *   EditarFormaComando            -> editarForm()
 *   EditarCommando                -> editar()
 * Cada método devuelve el nombre lógico de la vista, que el ViewResolver convierte en una JSP.
 */
@Controller
public class EmpleadoController {

    protected final Log logger = LogFactory.getLog(getClass());

    @Autowired
    private EmpleadoService empleadoService;

    // ---------- Listar ----------

    @GetMapping("/listar.htm")
    public String listar(Model model) {
        model.addAttribute("lista", empleadoService.listar());
        return "listar";
    }

    // ---------- Buscar ----------

    @GetMapping("/buscar.htm")
    public String buscarForm() {
        return "buscar";
    }

    @PostMapping("/buscar.htm")
    public String buscar(@RequestParam(name = "nombre", defaultValue = "") String nombre,
                         @RequestParam(name = "dni", defaultValue = "") String dni,
                         @RequestParam(name = "sexo", defaultValue = "") String sexo,
                         @RequestParam(name = "categoria", defaultValue = "") String categoria,
                         @RequestParam(name = "anyos", defaultValue = "") String anyos,
                         Model model) throws DatosNoCorrectosException {

        model.addAttribute("lista", empleadoService.buscar(nombre.trim(), dni.trim().toUpperCase(),
                sexo.trim(), categoria.trim(), anyos.trim()));
        return "resultados";
    }

    // ---------- Consultar salario ----------

    @GetMapping("/salario.htm")
    public String salarioForm() {
        return "salario";
    }

    @PostMapping("/salario.htm")
    public String salario(@RequestParam("dni") String dni, Model model) throws DatosNoCorrectosException {
        dni = dni.trim().toUpperCase();
        double sueldo = empleadoService.consultarSalario(dni);

        if (sueldo == -1) {
            throw new DatosNoCorrectosException("No existe ninguna nómina para el DNI " + dni + ".");
        }

        model.addAttribute("dni", dni);
        model.addAttribute("sueldo", sueldo);
        return "mostrarSalario";
    }

    // ---------- Editar ----------

    /** Carga el empleado y muestra el formulario (petición GET). */
    @GetMapping("/editar.htm")
    public String editarForm(@RequestParam("dni") String dni, Model model) throws DatosNoCorrectosException {
        Empleado e = empleadoService.obtener(dni);

        if (e == null) {
            throw new DatosNoCorrectosException("El empleado no existe.");
        }

        model.addAttribute("empleado", e);
        return "editar";
    }

    /**
     * Recibe el formulario (petición POST). Spring rellena el objeto Empleado con los datos del formulario
     * y @Valid lo valida; si hay errores se vuelve a mostrar el formulario con los mensajes.
     */
    @PostMapping("/editar.htm")
    public String editar(@Valid @ModelAttribute("empleado") Empleado empleado, BindingResult result, Model model)
            throws DatosNoCorrectosException {

        if (result.hasErrors()) {
            return "editar";
        }

        empleado.setNombre(empleado.getNombre().trim());
        double sueldo = empleadoService.editar(empleado);
        logger.info("Empleado " + empleado.getDni() + " actualizado. Nuevo sueldo: " + sueldo);

        model.addAttribute("mensaje", "Empleado " + empleado.getNombre()
                + " actualizado. Nuevo sueldo calculado: " + sueldo + " €.");
        return "mensaje";
    }
}