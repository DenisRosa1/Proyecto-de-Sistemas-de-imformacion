package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Tarifa;
import hn.choluteca.juntaagua.model.enums.CategoriaTarifa;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TarifaRepository extends JpaRepository<Tarifa, Integer> {
    Optional<Tarifa> findByCategoriaTarifaAndEstadoTarifa(CategoriaTarifa categoriaTarifa, EstadoTarifa estadoTarifa);
    List<Tarifa> findByEstadoTarifaOrderByCategoriaTarifaAsc(EstadoTarifa estadoTarifa);
    List<Tarifa> findAllByOrderByEstadoTarifaAscCategoriaTarifaAscFechaInicioVigenciaDesc();
}
