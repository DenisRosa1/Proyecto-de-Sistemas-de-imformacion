package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.OrdenCorte;
import hn.choluteca.juntaagua.model.enums.EstadoOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenCorteRepository extends JpaRepository<OrdenCorte, Integer> {
    List<OrdenCorte> findAllByOrderByFechaEmisionDescIdOrdenDesc();
    List<OrdenCorte> findByEstadoOrdenOrderByFechaEmisionDesc(EstadoOrden estadoOrden);
    long countByEstadoOrden(EstadoOrden estadoOrden);
}
