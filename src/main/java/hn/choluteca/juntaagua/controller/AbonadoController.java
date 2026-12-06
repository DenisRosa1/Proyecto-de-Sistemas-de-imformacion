package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Abonado;
import hn.choluteca.juntaagua.model.Pegue;
import hn.choluteca.juntaagua.model.enums.CategoriaTarifa;
import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import hn.choluteca.juntaagua.service.AbonadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AbonadoController {

    private final AbonadoService abonadoService;

    public AbonadoController(AbonadoService abonadoService) {
        this.abonadoService = abonadoService;
    }

    @GetMapping("/abonados")
    public String listarAbonados(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("abonados", abonadoService.listarTodos(q));
        model.addAttribute("q", q);
        model.addAttribute("nuevoAbonado", new Abonado());
        model.addAttribute("estados", EstadoGeneral.values());
        return "abonados/lista";
    }

    @PostMapping("/abonados/guardar")
    public String guardarAbonado(@ModelAttribute Abonado abonado, RedirectAttributes redirect) {
        try {
            abonadoService.guardarAbonado(abonado);
            redirect.addFlashAttribute("exito", "Abonado guardado correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al guardar abonado: " + e.getMessage());
        }
        return "redirect:/abonados";
    }

    @GetMapping("/pegues")
    public String listarPegues(@RequestParam(required = false) Integer idAbonado, Model model) {
        if (idAbonado != null) {
            model.addAttribute("pegues", abonadoService.listarPeguesPorAbonado(idAbonado));
            model.addAttribute("abonadoFiltro", abonadoService.buscarPorId(idAbonado));
        } else {
            model.addAttribute("pegues", abonadoService.listarTodosPegues());
        }
        model.addAttribute("abonados", abonadoService.listarTodos(null));
        model.addAttribute("categorias", CategoriaTarifa.values());
        model.addAttribute("estados", EstadoGeneral.values());
        model.addAttribute("nuevoPegue", new Pegue());
        return "abonados/pegues";
    }

    @PostMapping("/pegues/guardar")
    public String guardarPegue(@ModelAttribute Pegue pegue, @RequestParam Integer idAbonado, RedirectAttributes redirect) {
        try {
            pegue.setAbonado(abonadoService.buscarPorId(idAbonado));
            abonadoService.guardarPegue(pegue);
            redirect.addFlashAttribute("exito", "Pegue guardado correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al guardar pegue: " + e.getMessage());
        }
        return "redirect:/pegues";
    }
}
