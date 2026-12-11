package com.mycompany.web.controllers;

import java.util.Locale;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mycompany.business.entities.Empleado;
import com.mycompany.business.exceptions.DatosNoCorrectosException;
import com.mycompany.business.exceptions.EmpleadoNotFoundException;
import com.mycompany.business.services.EmpleadoService;

import jakarta.validation.Valid;

/**
 * Controlador de las pantallas (devuelve nombres de plantilla Thymeleaf).
 * El resultado de las operaciones llega a la vista a través del Model.
 */
@Controller
public class EmpleadoController {

    private final Log logger = LogFactory.getLog(getClass());

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    // ---------- Listar ----------

    @GetMapping("/empleados")
    public String listar(Model model) {
        model.addAttribute("lista", empleadoService.listar());
        return "listar";
    }

    // ---------- Buscar ----------

    @GetMapping("/empleados/buscar")
    public String buscarForm() {
        return "buscar";
    }

    @GetMapping("/empleados/resultados")
    public String resultados(@RequestParam(name = "nombre", required = false) String nombre,
                             @RequestParam(name = "dni", required = false) String dni,
                             @RequestParam(name = "sexo", required = false) String sexo,
                             @RequestParam(name = "categoria", required = false) Integer categoria,
                             @RequestParam(name = "anyos", required = false) Integer anyos,
                             Model model) {
        model.addAttribute("lista", empleadoService.buscar(nombre, dni, sexo, categoria, anyos));
        return "resultados";
    }

    // ---------- Consultar salario ----------

    @GetMapping("/empleados/salario")
    public String salarioForm() {
        return "salario";
    }

    @GetMapping("/empleados/salario/resultado")
    public String salario(@RequestParam("dni") String dni, Model model) throws EmpleadoNotFoundException {
        String dniNormalizado = dni.trim().toUpperCase(Locale.ROOT);
        model.addAttribute("dni", dniNormalizado);
        model.addAttribute("sueldo", empleadoService.consultarSalario(dniNormalizado));
        return "mostrarSalario";
    }

    // ---------- Editar ----------

    @GetMapping("/empleados/{dni}/editar")
    public String editarForm(@PathVariable("dni") String dni, Model model) throws EmpleadoNotFoundException {
        model.addAttribute("empleado", empleadoService.obtener(dni.trim().toUpperCase(Locale.ROOT)));
        return "editar";
    }

    /**
     * Recibe el formulario. @Valid valida el Empleado; si hay errores se vuelve a mostrar el formulario.
     * Si todo va bien se redirige al listado (patrón Post-Redirect-Get) para que al refrescar
     * el navegador no se reenvíe el formulario.
     */
    @PostMapping("/empleados/{dni}/editar")
    public String editar(@PathVariable("dni") String dni,
                         @Valid @ModelAttribute("empleado") Empleado empleado,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) throws DatosNoCorrectosException {

        empleado.setDni(dni.trim().toUpperCase(Locale.ROOT)); // el DNI manda el de la URL, no el del formulario
        if (result.hasErrors()) {
            return "editar";
        }

        empleado.setNombre(empleado.getNombre().trim());
        double sueldo = empleadoService.editar(empleado);
        logger.info("Empleado " + empleado.getDni() + " actualizado. Nuevo sueldo: " + sueldo);

        redirectAttributes.addFlashAttribute("mensaje", "Empleado " + empleado.getNombre()
                + " actualizado. Nuevo sueldo calculado: " + sueldo + " €.");
        return "redirect:/empleados";
    }
}