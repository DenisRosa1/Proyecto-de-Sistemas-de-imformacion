package hn.choluteca.juntaagua.service;

import hn.choluteca.juntaagua.model.*;
import hn.choluteca.juntaagua.model.enums.EstadoCobro;
import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import hn.choluteca.juntaagua.model.enums.FormaPago;
import hn.choluteca.juntaagua.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class CobroPagoService {

    private final CobroRepository cobroRepository;
    private final PagoRepository pagoRepository;
    private final PegueRepository pegueRepository;
    private final TarifaRepository tarifaRepository;
    private final UsuarioRepository usuarioRepository;

    public CobroPagoService(CobroRepository cobroRepository, PagoRepository pagoRepository,
                            PegueRepository pegueRepository, TarifaRepository tarifaRepository,
                            UsuarioRepository usuarioRepository) {
        this.cobroRepository = cobroRepository;
        this.pagoRepository = pagoRepository;
        this.pegueRepository = pegueRepository;
        this.tarifaRepository = tarifaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Cobro> listarTodosCobros() {
        return cobroRepository.findAllByOrderByPeriodoAnioDescPeriodoMesDescIdCobroDesc();
    }

    public List<Cobro> listarCobrosPorAbonado(Integer idAbonado) {
        return cobroRepository.findByPegueAbonadoIdAbonadoOrderByPeriodoAnioDescPeriodoMesDesc(idAbonado);
    }

    public List<Cobro> listarCobrosPendientes() {
        return cobroRepository.findByEstadoCobroInOrderByFechaVencimientoAsc(
                List.of(EstadoCobro.PENDIENTE, EstadoCobro.PARCIAL));
    }

    public Cobro buscarCobroPorId(Integer idCobro) {
        return cobroRepository.findById(idCobro)
                .orElseThrow(() -> new IllegalArgumentException("Cobro no encontrado: " + idCobro));
    }

    public List<Pago> listarTodosPagos() {
        return pagoRepository.findAllByOrderByFechaPagoDescIdPagoDesc();
    }

    @Transactional
    public int generarCobrosMensuales(int anio, int mes, Integer idUsuarioGenera) {
        Usuario usuario = usuarioRepository.findById(idUsuarioGenera)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        List<Pegue> peguesActivos = pegueRepository.findByEstadoPegue(EstadoGeneral.ACTIVO);
        int generados = 0;

        LocalDate fechaEmision = LocalDate.of(anio, mes, 1);
        LocalDate fechaVencimiento = fechaEmision.withDayOfMonth(Math.min(20, fechaEmision.lengthOfMonth()));

        for (Pegue pegue : peguesActivos) {
            if (cobroRepository.existsByPegueIdPegueAndPeriodoAnioAndPeriodoMes(pegue.getIdPegue(), anio, mes)) {
                continue;
            }
            Tarifa tarifaVigente = tarifaRepository
                    .findByCategoriaTarifaAndEstadoTarifa(pegue.getCategoriaTarifa(), EstadoTarifa.VIGENTE)
                    .orElseThrow(() -> new IllegalStateException(
                            "No existe tarifa VIGENTE para la categoría " + pegue.getCategoriaTarifa()));

            Cobro cobro = new Cobro();
            cobro.setPegue(pegue);
            cobro.setTarifa(tarifaVigente);
            cobro.setUsuarioGenera(usuario);
            cobro.setPeriodoAnio(anio);
            cobro.setPeriodoMes(mes);
            cobro.setFechaEmision(fechaEmision);
            cobro.setFechaVencimiento(fechaVencimiento);
            cobro.setNumeroRecibo(String.format("REC-%04d%02d-%03d", anio, mes, pegue.getIdPegue()));
            cobro.setMontoCuotaFija(tarifaVigente.getCuotaFija());
            cobro.setMontoMora(BigDecimal.ZERO);
            cobro.setMontoReconexion(BigDecimal.ZERO);
            cobro.setTotalCobro(tarifaVigente.getCuotaFija());
            cobro.setSaldoPendiente(tarifaVigente.getCuotaFija());
            cobro.setEstadoCobro(EstadoCobro.PENDIENTE);

            cobroRepository.save(cobro);
            generados++;
        }
        return generados;
    }

    @Transactional
    public Pago registrarPago(Integer idCobro, Integer idUsuarioTesorero, BigDecimal montoPagado,
                              FormaPago formaPago, String numeroComprobante, String observacion) {
        Cobro cobro = buscarCobroPorId(idCobro);
        Usuario tesorero = usuarioRepository.findById(idUsuarioTesorero)
                .orElseThrow(() -> new IllegalArgumentException("Usuario tesorero no encontrado"));

        Pago pago = new Pago();
        pago.setCobro(cobro);
        pago.setUsuarioTesorero(tesorero);
        pago.setMontoPagado(montoPagado);
        pago.setFormaPago(formaPago);
        pago.setNumeroComprobante(numeroComprobante);
        pago.setObservacion(observacion);

        return pagoRepository.save(pago);
    }
}
