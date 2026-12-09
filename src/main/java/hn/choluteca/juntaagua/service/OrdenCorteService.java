package hn.choluteca.juntaagua.service;

import hn.choluteca.juntaagua.model.OrdenCorte;
import hn.choluteca.juntaagua.model.Pegue;
import hn.choluteca.juntaagua.model.Tarifa;
import hn.choluteca.juntaagua.model.Usuario;
import hn.choluteca.juntaagua.model.enums.EstadoOrden;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import hn.choluteca.juntaagua.model.enums.TipoOrden;
import hn.choluteca.juntaagua.repository.OrdenCorteRepository;
import hn.choluteca.juntaagua.repository.PegueRepository;
import hn.choluteca.juntaagua.repository.TarifaRepository;
import hn.choluteca.juntaagua.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrdenCorteService {

    private final OrdenCorteRepository ordenCorteRepository;
    private final PegueRepository pegueRepository;
    private final TarifaRepository tarifaRepository;
    private final UsuarioRepository usuarioRepository;

    public OrdenCorteService(OrdenCorteRepository ordenCorteRepository, PegueRepository pegueRepository,
                             TarifaRepository tarifaRepository, UsuarioRepository usuarioRepository) {
        this.ordenCorteRepository = ordenCorteRepository;
        this.pegueRepository = pegueRepository;
        this.tarifaRepository = tarifaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<OrdenCorte> listarTodas() {
        return ordenCorteRepository.findAllByOrderByFechaEmisionDescIdOrdenDesc();
    }

    public OrdenCorte buscarPorId(Integer id) {
        return ordenCorteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + id));
    }

    @Transactional
    public OrdenCorte emitirOrden(Integer idPegue, TipoOrden tipoOrden, Integer diasAtraso,
                                  BigDecimal saldoMora, String observacion, Integer idUsuarioAprueba) {
        Pegue pegue = pegueRepository.findById(idPegue)
                .orElseThrow(() -> new IllegalArgumentException("Pegue no encontrado"));
        Usuario aprueba = usuarioRepository.findById(idUsuarioAprueba)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        BigDecimal costoReconexion = tarifaRepository
                .findByCategoriaTarifaAndEstadoTarifa(pegue.getCategoriaTarifa(), EstadoTarifa.VIGENTE)
                .map(Tarifa::getCostoReconexion)
                .orElse(BigDecimal.ZERO);

        OrdenCorte orden = new OrdenCorte();
        orden.setPegue(pegue);
        orden.setUsuarioAprueba(aprueba);
        orden.setTipoOrden(tipoOrden);
        orden.setDiasAtraso(diasAtraso != null ? diasAtraso : 0);
        orden.setSaldoMoraAlEmitir(saldoMora != null ? saldoMora : BigDecimal.ZERO);
        orden.setMontoReconexion(tipoOrden == TipoOrden.AVISO_MORA ? BigDecimal.ZERO : costoReconexion);
        orden.setFechaEmision(LocalDate.now());
        orden.setEstadoOrden(EstadoOrden.PENDIENTE);
        orden.setObservacion(observacion);
        orden.setNumeroOrden("ORD-" + LocalDate.now().getYear() + "-" + String.format("%04d", System.currentTimeMillis() % 10000));

        return ordenCorteRepository.save(orden);
    }

    @Transactional
    public void notificarOrden(Integer idOrden) {
        OrdenCorte orden = buscarPorId(idOrden);
        orden.setEstadoOrden(EstadoOrden.NOTIFICADA);
        orden.setFechaNotificacion(LocalDate.now());
        ordenCorteRepository.save(orden);
    }

    @Transactional
    public void ejecutarOrden(Integer idOrden, Integer idUsuarioEjecuta) {
        OrdenCorte orden = buscarPorId(idOrden);
        Usuario ejecuta = usuarioRepository.findById(idUsuarioEjecuta)
                .orElseThrow(() -> new IllegalArgumentException("Usuario fontanero no encontrado"));
        orden.setUsuarioEjecuta(ejecuta);
        orden.setEstadoOrden(EstadoOrden.EJECUTADA);
        orden.setFechaEjecucion(LocalDate.now());
        ordenCorteRepository.save(orden);
    }
}
