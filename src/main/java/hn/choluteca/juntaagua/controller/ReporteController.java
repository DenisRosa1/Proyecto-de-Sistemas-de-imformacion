package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Cobro;
import hn.choluteca.juntaagua.repository.CobroRepository;
import hn.choluteca.juntaagua.repository.EgresoRepository;
import hn.choluteca.juntaagua.repository.OrdenCorteRepository;
import hn.choluteca.juntaagua.repository.PagoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final CobroRepository cobroRepository;
    private final PagoRepository pagoRepository;
    private final EgresoRepository egresoRepository;
    private final OrdenCorteRepository ordenCorteRepository;

    public ReporteController(CobroRepository cobroRepository, PagoRepository pagoRepository,
                             EgresoRepository egresoRepository, OrdenCorteRepository ordenCorteRepository) {
        this.cobroRepository = cobroRepository;
        this.pagoRepository = pagoRepository;
        this.egresoRepository = egresoRepository;
        this.ordenCorteRepository = ordenCorteRepository;
    }

    @GetMapping
    public String index(@RequestParam(required = false) Integer anio,
                        @RequestParam(required = false) Integer mes,
                        Model model) {
        LocalDate hoy = LocalDate.now();
        int anioFiltro = (anio != null) ? anio : hoy.getYear();
        int mesFiltro = (mes != null) ? mes : hoy.getMonthValue();

        // Reporte 1: Abonados y pegues en mora
        List<Cobro> cobrosMora = cobroRepository.findCobrosEnMora(hoy);
        model.addAttribute("cobrosMora", cobrosMora);
        model.addAttribute("hoy", hoy);
        model.addAttribute("chronoDays", ChronoUnit.DAYS);

        // Reporte 2: Recaudación mensual desglosada
        List<Object[]> recaudacionDesglosada = pagoRepository.findRecaudacionDesglosada(anioFiltro, mesFiltro);
        model.addAttribute("recaudacionDesglosada", recaudacionDesglosada);

        // Reporte 3: Balance financiero mensual
        BigDecimal totalIngresos = pagoRepository.sumIngresosPorMes(anioFiltro, mesFiltro);
        BigDecimal totalEgresos = egresoRepository.sumEgresosPorMes(anioFiltro, mesFiltro);
        BigDecimal balanceNeto = totalIngresos.subtract(totalEgresos);
        model.addAttribute("totalIngresos", totalIngresos);
        model.addAttribute("totalEgresos", totalEgresos);
        model.addAttribute("balanceNeto", balanceNeto);
        model.addAttribute("egresosMes", egresoRepository.findByAnioAndMes(anioFiltro, mesFiltro));

        // Reporte 4: Historial de órdenes de corte y reconexión
        model.addAttribute("ordenesHistorial", ordenCorteRepository.findAllByOrderByFechaEmisionDescIdOrdenDesc());

        model.addAttribute("anioFiltro", anioFiltro);
        model.addAttribute("mesFiltro", mesFiltro);
        return "reportes/index";
    }
}
