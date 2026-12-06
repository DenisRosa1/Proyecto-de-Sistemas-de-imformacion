package hn.choluteca.juntaagua.service;

import hn.choluteca.juntaagua.model.Abonado;
import hn.choluteca.juntaagua.model.Pegue;
import hn.choluteca.juntaagua.repository.AbonadoRepository;
import hn.choluteca.juntaagua.repository.PegueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AbonadoService {

    private final AbonadoRepository abonadoRepository;
    private final PegueRepository pegueRepository;

    public AbonadoService(AbonadoRepository abonadoRepository, PegueRepository pegueRepository) {
        this.abonadoRepository = abonadoRepository;
        this.pegueRepository = pegueRepository;
    }

    public List<Abonado> listarTodos(String filtro) {
        if (filtro != null && !filtro.isBlank()) {
            return abonadoRepository.findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCaseOrIdentidadDniContainingIgnoreCase(
                    filtro, filtro, filtro);
        }
        return abonadoRepository.findAll();
    }

    public Abonado buscarPorId(Integer id) {
        return abonadoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Abonado no encontrado: " + id));
    }

    @Transactional
    public Abonado guardarAbonado(Abonado abonado) {
        return abonadoRepository.save(abonado);
    }

    public List<Pegue> listarTodosPegues() {
        return pegueRepository.findAll();
    }

    public List<Pegue> listarPeguesPorAbonado(Integer idAbonado) {
        return pegueRepository.findByAbonadoIdAbonado(idAbonado);
    }

    public Pegue buscarPeguePorId(Integer idPegue) {
        return pegueRepository.findById(idPegue)
                .orElseThrow(() -> new IllegalArgumentException("Pegue no encontrado: " + idPegue));
    }

    @Transactional
    public Pegue guardarPegue(Pegue pegue) {
        return pegueRepository.save(pegue);
    }
}
