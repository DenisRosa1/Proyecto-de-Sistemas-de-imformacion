package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Egreso;
import hn.choluteca.juntaagua.model.Empleado;
import hn.choluteca.juntaagua.repository.BitacoraAuditoriaRepository;
import hn.choluteca.juntaagua.repository.CategoriaEgresoRepository;
import hn.choluteca.juntaagua.repository.EmpleadoRepository;
import hn.choluteca.juntaagua.security.CustomUserDetails;
import hn.choluteca.juntaagua.service.EgresoService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EgresoController {

    private final EgresoService egresoService;
    private final CategoriaEgresoRepository categoriaRepository;
    private final EmpleadoRepository empleadoRepository;
    private final BitacoraAuditoriaRepository bitacoraRepository;

    public EgresoController(EgresoService egresoService, CategoriaEgresoRepository categoriaRepository,
                            EmpleadoRepository empleadoRepository, BitacoraAuditoriaRepository bitacoraRepository) {
        this.egresoService = egresoService;
        this.categoriaRepository = categoriaRepository;
        this.empleadoRepository = empleadoRepository;
        this.bitacoraRepository = bitacoraRepository;
    }

    @GetMapping("/egresos")
    public String listarEgresos(Model model) {
        model.addAttribute("egresos", egresoService.listarTodosEgresos());
        model.addAttribute("categorias", egresoService.listarCategorias());
        model.addAttribute("empleados", egresoService.listarEmpleados());
        model.addAttribute("nuevoEgreso", new Egreso());
        return "egresos/lista";
    }

    @PostMapping("/egresos/guardar")
    public String guardarEgreso(@ModelAttribute Egreso egreso,
                                @RequestParam Integer idCategoria,
                                @RequestParam(required = false) Integer idEmpleado,
                                @AuthenticationPrincipal CustomUserDetails user,
                                RedirectAttributes redirect) {
        try {
            egreso.setCategoria(categoriaRepository.findById(idCategoria).orElseThrow());
            if (idEmpleado != null) {
                egreso.setEmpleado(empleadoRepository.findById(idEmpleado).orElse(null));
            }
            egresoService.registrarEgreso(egreso, user.getIdUsuario());
            redirect.addFlashAttribute("exito", "Egreso registrado correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al registrar egreso: " + e.getMessage());
        }
        return "redirect:/egresos";
    }

    @GetMapping("/empleados")
    public String listarEmpleados(Model model) {
        model.addAttribute("empleados", egresoService.listarEmpleados());
        model.addAttribute("nuevoEmpleado", new Empleado());
        return "egresos/empleados";
    }

    @PostMapping("/empleados/guardar")
    public String guardarEmpleado(@ModelAttribute Empleado empleado, RedirectAttributes redirect) {
        try {
            egresoService.guardarEmpleado(empleado);
            redirect.addFlashAttribute("exito", "Empleado guardado correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al guardar empleado: " + e.getMessage());
        }
        return "redirect:/empleados";
    }

    @GetMapping("/bitacora")
    public String verBitacora(Model model) {
        model.addAttribute("registros", bitacoraRepository.findTop200ByOrderByFechaEventoDescIdBitacoraDesc());
        return "bitacora/lista";
    }
}
