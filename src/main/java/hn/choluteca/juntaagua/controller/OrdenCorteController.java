package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.enums.TipoOrden;
import hn.choluteca.juntaagua.security.CustomUserDetails;
import hn.choluteca.juntaagua.service.AbonadoService;
import hn.choluteca.juntaagua.service.OrdenCorteService;
import hn.choluteca.juntaagua.service.SqlExceptionUtil;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/ordenes")
public class OrdenCorteController {

    private final OrdenCorteService ordenCorteService;
    private final AbonadoService abonadoService;

    public OrdenCorteController(OrdenCorteService ordenCorteService, AbonadoService abonadoService) {
        this.ordenCorteService = ordenCorteService;
        this.abonadoService = abonadoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ordenes", ordenCorteService.listarTodas());
        model.addAttribute("pegues", abonadoService.listarTodosPegues());
        model.addAttribute("tiposOrden", TipoOrden.values());
        return "ordenes/lista";
    }

    @PostMapping("/emitir")
    public String emitir(@RequestParam Integer idPegue,
                         @RequestParam TipoOrden tipoOrden,
                         @RequestParam(defaultValue = "0") Integer diasAtraso,
                         @RequestParam(defaultValue = "0.00") BigDecimal saldoMora,
                         @RequestParam(required = false) String observacion,
                         @AuthenticationPrincipal CustomUserDetails user,
                         RedirectAttributes redirect) {
        try {
            ordenCorteService.emitirOrden(idPegue, tipoOrden, diasAtraso, saldoMora, observacion, user.getIdUsuario());
            redirect.addFlashAttribute("exito", "Orden emitida correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Regla de negocio (Trigger): " + SqlExceptionUtil.extraerMensajeTrigger(e));
        }
        return "redirect:/ordenes";
    }

    @PostMapping("/notificar/{id}")
    public String notificar(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            ordenCorteService.notificarOrden(id);
            redirect.addFlashAttribute("exito", "Orden marcada como NOTIFICADA.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", SqlExceptionUtil.extraerMensajeTrigger(e));
        }
        return "redirect:/ordenes";
    }

    @PostMapping("/ejecutar/{id}")
    public String ejecutar(@PathVariable Integer id,
                           @AuthenticationPrincipal CustomUserDetails user,
                           RedirectAttributes redirect) {
        try {
            ordenCorteService.ejecutarOrden(id, user.getIdUsuario());
            redirect.addFlashAttribute("exito", "Orden ejecutada correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", SqlExceptionUtil.extraerMensajeTrigger(e));
        }
        return "redirect:/ordenes";
    }
}
