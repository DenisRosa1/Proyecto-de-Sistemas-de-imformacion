package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Cobro;
import hn.choluteca.juntaagua.model.Pegue;
import hn.choluteca.juntaagua.model.enums.EstadoCobro;
import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import hn.choluteca.juntaagua.model.enums.EstadoOrden;
import hn.choluteca.juntaagua.repository.AbonadoRepository;
import hn.choluteca.juntaagua.repository.CobroRepository;
import hn.choluteca.juntaagua.repository.OrdenCorteRepository;
import hn.choluteca.juntaagua.repository.PegueRepository;
import hn.choluteca.juntaagua.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@Controller
public class HomeController {

    private final AbonadoRepository abonadoRepository;
    private final PegueRepository pegueRepository;
    private final CobroRepository cobroRepository;
    private final OrdenCorteRepository ordenCorteRepository;

    public HomeController(AbonadoRepository abonadoRepository, PegueRepository pegueRepository,
                          CobroRepository cobroRepository, OrdenCorteRepository ordenCorteRepository) {
        this.abonadoRepository = abonadoRepository;
        this.pegueRepository = pegueRepository;
        this.cobroRepository = cobroRepository;
        this.ordenCorteRepository = ordenCorteRepository;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        model.addAttribute("usuario", user);

        if ("ABONADO".equals(user.getNombreRol()) && user.getIdAbonado() != null) {
            Integer idAbonado = user.getIdAbonado();
            List<Pegue> misPegues = pegueRepository.findByAbonadoIdAbonado(idAbonado);
            List<Cobro> misCobros = cobroRepository.findByPegueAbonadoIdAbonadoOrderByPeriodoAnioDescPeriodoMesDesc(idAbonado);

            BigDecimal miSaldoPendiente = misCobros.stream()
                    .map(Cobro::getSaldoPendiente)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            long recibosPagados = misCobros.stream()
                    .filter(c -> c.getEstadoCobro() == EstadoCobro.PAGADO)
                    .count();

            long recibosPendientes = misCobros.stream()
                    .filter(c -> c.getEstadoCobro() != EstadoCobro.PAGADO && c.getEstadoCobro() != EstadoCobro.ANULADO)
                    .count();

            // Orden cronológico para la gráfica
            List<Cobro> cobrosGrafica = new java.util.ArrayList<>(misCobros);
            Collections.reverse(cobrosGrafica);

            model.addAttribute("misPegues", misPegues);
            model.addAttribute("misCobros", misCobros);
            model.addAttribute("miSaldoPendiente", miSaldoPendiente);
            model.addAttribute("recibosPagados", recibosPagados);
            model.addAttribute("recibosPendientes", recibosPendientes);
            model.addAttribute("graficaLabels", cobrosGrafica.stream()
                    .map(c -> c.getPeriodoMes() + "/" + c.getPeriodoAnio() + " (" + c.getPegue().getCodigoPegue() + ")")
                    .toList());
            model.addAttribute("graficaTotales", cobrosGrafica.stream()
                    .map(Cobro::getTotalCobro)
                    .toList());
            model.addAttribute("graficaSaldos", cobrosGrafica.stream()
                    .map(Cobro::getSaldoPendiente)
                    .toList());
            return "dashboard";
        }

        model.addAttribute("totalAbonados", abonadoRepository.count());
        model.addAttribute("peguesActivos", pegueRepository.countByEstadoPegue(EstadoGeneral.ACTIVO));
        model.addAttribute("peguesCortados", pegueRepository.countByEstadoPegue(EstadoGeneral.CORTADO));
        model.addAttribute("saldoPendiente", cobroRepository.sumSaldoPendienteTotal());
        model.addAttribute("ordenesPendientes", ordenCorteRepository.countByEstadoOrden(EstadoOrden.PENDIENTE));
        return "dashboard";
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "acceso-denegado";
    }
}
