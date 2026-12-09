package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Cobro;
import hn.choluteca.juntaagua.model.Pago;
import hn.choluteca.juntaagua.model.enums.FormaPago;
import hn.choluteca.juntaagua.repository.PagoRepository;
import hn.choluteca.juntaagua.security.CustomUserDetails;
import hn.choluteca.juntaagua.service.CobroPagoService;
import hn.choluteca.juntaagua.service.SqlExceptionUtil;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class CobroPagoController {

    private final CobroPagoService cobroPagoService;
    private final PagoRepository pagoRepository;

    public CobroPagoController(CobroPagoService cobroPagoService, PagoRepository pagoRepository) {
        this.cobroPagoService = cobroPagoService;
        this.pagoRepository = pagoRepository;
    }

    @GetMapping("/cobros")
    public String listarCobros(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        if ("ABONADO".equals(user.getNombreRol()) && user.getIdAbonado() != null) {
            model.addAttribute("cobros", cobroPagoService.listarCobrosPorAbonado(user.getIdAbonado()));
        } else {
            model.addAttribute("cobros", cobroPagoService.listarTodosCobros());
        }
        model.addAttribute("anioActual", LocalDate.now().getYear());
        model.addAttribute("mesActual", LocalDate.now().getMonthValue());
        model.addAttribute("formasPago", FormaPago.values());
        return "cobros/lista";
    }

    @PostMapping("/cobros/generar")
    public String generarCobros(@RequestParam int anio, @RequestParam int mes,
                                @AuthenticationPrincipal CustomUserDetails user,
                                RedirectAttributes redirect) {
        try {
            int generados = cobroPagoService.generarCobrosMensuales(anio, mes, user.getIdUsuario());
            redirect.addFlashAttribute("exito", "Se generaron " + generados + " cobros para el período " + mes + "/" + anio + ".");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", SqlExceptionUtil.extraerMensajeTrigger(e));
        }
        return "redirect:/cobros";
    }

    @GetMapping("/pagos")
    public String listarPagos(Model model) {
        model.addAttribute("pagos", cobroPagoService.listarTodosPagos());
        model.addAttribute("cobrosPendientes", cobroPagoService.listarCobrosPendientes());
        model.addAttribute("formasPago", FormaPago.values());
        return "cobros/pagos";
    }

    @PostMapping("/pagos/registrar")
    public String registrarPago(@RequestParam Integer idCobro,
                                @RequestParam BigDecimal montoPagado,
                                @RequestParam FormaPago formaPago,
                                @RequestParam String numeroComprobante,
                                @RequestParam(required = false) String observacion,
                                @AuthenticationPrincipal CustomUserDetails user,
                                RedirectAttributes redirect) {
        try {
            cobroPagoService.registrarPago(idCobro, user.getIdUsuario(), montoPagado, formaPago, numeroComprobante, observacion);
            redirect.addFlashAttribute("exito", "Pago registrado exitosamente. Saldo y bitácora actualizados.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Validación de Base de Datos: " + SqlExceptionUtil.extraerMensajeTrigger(e));
        }
        return "redirect:/pagos";
    }

    @GetMapping("/cobros/recibo/{id}")
    public String verRecibo(@PathVariable Integer id,
                            @AuthenticationPrincipal CustomUserDetails user,
                            Model model) {
        Cobro cobro = cobroPagoService.buscarCobroPorId(id);
        if ("ABONADO".equals(user.getNombreRol()) && user.getIdAbonado() != null
                && !cobro.getPegue().getAbonado().getIdAbonado().equals(user.getIdAbonado())) {
            return "redirect:/acceso-denegado";
        }
        model.addAttribute("cobro", cobro);
        return "cobros/recibo";
    }

    @GetMapping("/pagos/factura/{id}")
    public String verFactura(@PathVariable Integer id, Model model) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pago no encontrado: " + id));
        model.addAttribute("pago", pago);
        return "cobros/factura";
    }
}
