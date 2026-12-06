package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Tarifa;
import hn.choluteca.juntaagua.model.enums.CategoriaTarifa;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import hn.choluteca.juntaagua.service.TarifaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tarifas")
public class TarifaController {

    private final TarifaService tarifaService;

    public TarifaController(TarifaService tarifaService) {
        this.tarifaService = tarifaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tarifas", tarifaService.listarTodas());
        model.addAttribute("nuevaTarifa", new Tarifa());
        model.addAttribute("categorias", CategoriaTarifa.values());
        model.addAttribute("estados", EstadoTarifa.values());
        return "tarifas/lista";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Tarifa tarifa, RedirectAttributes redirect) {
        try {
            tarifaService.guardarNuevaTarifa(tarifa);
            redirect.addFlashAttribute("exito", "Tarifa guardada. Si se marcó VIGENTE, se cerró la vigencia anterior.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al guardar tarifa: " + e.getMessage());
        }
        return "redirect:/tarifas";
    }

    @PostMapping("/cerrar/{id}")
    public String cerrarVigencia(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            tarifaService.cerrarVigencia(id);
            redirect.addFlashAttribute("exito", "Vigencia de tarifa cerrada (INACTIVA).");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al cerrar vigencia: " + e.getMessage());
        }
        return "redirect:/tarifas";
    }
}
