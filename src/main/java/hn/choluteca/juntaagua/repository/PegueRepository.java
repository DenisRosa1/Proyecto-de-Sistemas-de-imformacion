package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Pegue;
import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PegueRepository extends JpaRepository<Pegue, Integer> {
    List<Pegue> findByAbonadoIdAbonado(Integer idAbonado);
    List<Pegue> findByEstadoPegue(EstadoGeneral estadoPegue);
    long countByEstadoPegue(EstadoGeneral estadoPegue);
}
