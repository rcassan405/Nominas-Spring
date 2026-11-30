package com.mycompany.nominas.controller;

import com.mycompany.nominas.dao.EmpleadoDAO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Controller
public class NominasController {
    private final EmpleadoDAO empleados;

    public NominasController(EmpleadoDAO empleados) {
        this.empleados = empleados;
    }

    @GetMapping({"/", "/index.html"})
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/empleados")
    public String listar(Model model) {
        model.addAttribute("titulo", "Empleados");
        model.addAttribute("volver", "/");
        model.addAttribute("empleados", empleados.obtenerTodos());
        return "empleados";
    }

    @GetMapping({"/empleados/buscar", "/buscarModificar.jsp"})
    public String formularioBusqueda() {
        return "buscar";
    }

    @GetMapping("/empleados/resultados")
    public String buscar(@RequestParam(name = "dni", required = false) String dni,
                         @RequestParam(name = "nombre", required = false) String nombre,
                         @RequestParam(name = "sexo", required = false) String sexo,
                         @RequestParam(name = "categoria", required = false) Integer categoria,
                         @RequestParam(name = "anyos", required = false) Integer anyos,
                         Model model, HttpServletResponse response) {
        if ((categoria != null && (categoria < 1 || categoria > 10))
                || (anyos != null && anyos < 0)) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            model.addAttribute("mensaje", "Indica una categoría del 1 al 10 y años trabajados iguales o superiores a cero.");
            return "buscar";
        }
        model.addAttribute("titulo", "Resultados de búsqueda");
        model.addAttribute("volver", "/empleados/buscar");
        model.addAttribute("empleados", empleados.buscar(dni, nombre, sexo, categoria, anyos));
        return "empleados";
    }

    @GetMapping({"/salarios", "/buscarSalario.jsp"})
    public String formularioSalario() {
        return "salario";
    }

    @GetMapping("/salarios/consulta")
    public String consultar(@RequestParam(name = "dni", defaultValue = "") String dni,
                            Model model, HttpServletResponse response) {
        if (dni.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            model.addAttribute("mensaje", "Indica el DNI del empleado.");
            return "salario";
        }

        model.addAttribute("dni", dni.strip());
        var sueldo = empleados.obtenerSalarioPorDni(dni.strip());
        if (sueldo.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            model.addAttribute("mensaje", "No se encontró una nómina para ese DNI.");
            return "salario";
        }

        model.addAttribute("sueldo", sueldo.get());
        return "salario";
    }

    @GetMapping(path = "/controlador", params = "accion=mostrarEmpleados")
    public String listarAnterior(Model model) {
        return listar(model);
    }

    @GetMapping(path = "/controlador", params = "accion=buscarEmpleados")
    public String buscarAnterior(@RequestParam(name = "dni", required = false) String dni,
                                 @RequestParam(name = "nombre", required = false) String nombre,
                                 @RequestParam(name = "sexo", required = false) String sexo,
                                 @RequestParam(name = "categoria", required = false) Integer categoria,
                                 @RequestParam(name = "anyos", required = false) Integer anyos,
                                 Model model, HttpServletResponse response) {
        return buscar(dni, nombre, sexo, categoria, anyos, model, response);
    }

    @GetMapping(path = "/controlador", params = "accion=consultarSalario")
    public String consultarAnterior(@RequestParam(name = "dni", defaultValue = "") String dni,
                                    Model model, HttpServletResponse response) {
        return consultar(dni, model, response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String filtroInvalido(Model model) {
        model.addAttribute("mensaje", "La categoría y los años trabajados deben ser números enteros.");
        return "buscar";
    }

    @ExceptionHandler(DataAccessException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String errorDatos(Model model) {
        model.addAttribute("mensaje", "No se pudieron consultar los datos. Comprueba la conexión con MariaDB.");
        return "error";
    }
}
