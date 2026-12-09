package hn.choluteca.juntaagua.service;

import hn.choluteca.juntaagua.model.Tarifa;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import hn.choluteca.juntaagua.repository.TarifaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TarifaService {

    private final TarifaRepository tarifaRepository;

    public TarifaService(TarifaRepository tarifaRepository) {
        this.tarifaRepository = tarifaRepository;
    }

    public List<Tarifa> listarTodas() {
        return tarifaRepository.findAllByOrderByEstadoTarifaAscCategoriaTarifaAscFechaInicioVigenciaDesc();
    }

    public List<Tarifa> listarVigentes() {
        return tarifaRepository.findByEstadoTarifaOrderByCategoriaTarifaAsc(EstadoTarifa.VIGENTE);
    }

    public Tarifa buscarPorId(Integer id) {
        return tarifaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarifa no encontrada: " + id));
    }

    @Transactional
    public Tarifa guardarNuevaTarifa(Tarifa nuevaTarifa) {
        if (nuevaTarifa.getEstadoTarifa() == EstadoTarifa.VIGENTE) {
            tarifaRepository.findByCategoriaTarifaAndEstadoTarifa(nuevaTarifa.getCategoriaTarifa(), EstadoTarifa.VIGENTE)
                    .ifPresent(anterior -> {
                        if (!anterior.getIdTarifa().equals(nuevaTarifa.getIdTarifa())) {
                            anterior.setEstadoTarifa(EstadoTarifa.INACTIVA);
                            anterior.setFechaFinVigencia(LocalDate.now());
                            tarifaRepository.save(anterior);
                        }
                    });
        }
        return tarifaRepository.save(nuevaTarifa);
    }

    @Transactional
    public void cerrarVigencia(Integer idTarifa) {
        Tarifa tarifa = buscarPorId(idTarifa);
        tarifa.setEstadoTarifa(EstadoTarifa.INACTIVA);
        tarifa.setFechaFinVigencia(LocalDate.now());
        tarifaRepository.save(tarifa);
    }
}
