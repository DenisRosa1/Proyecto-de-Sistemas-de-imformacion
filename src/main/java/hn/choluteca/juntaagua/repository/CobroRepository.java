package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Cobro;
import hn.choluteca.juntaagua.model.enums.EstadoCobro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface CobroRepository extends JpaRepository<Cobro, Integer> {
    List<Cobro> findAllByOrderByPeriodoAnioDescPeriodoMesDescIdCobroDesc();
    List<Cobro> findByPegueAbonadoIdAbonadoOrderByPeriodoAnioDescPeriodoMesDesc(Integer idAbonado);
    List<Cobro> findByEstadoCobroInOrderByFechaVencimientoAsc(List<EstadoCobro> estados);
    boolean existsByPegueIdPegueAndPeriodoAnioAndPeriodoMes(Integer idPegue, Integer anio, Integer mes);

    @Query("SELECT COALESCE(SUM(c.saldoPendiente), 0) FROM Cobro c WHERE c.estadoCobro IN ('PENDIENTE', 'PARCIAL')")
    BigDecimal sumSaldoPendienteTotal();

    @Query("SELECT c FROM Cobro c WHERE c.estadoCobro IN ('PENDIENTE', 'PARCIAL') AND c.fechaVencimiento < :hoy ORDER BY c.fechaVencimiento ASC")
    List<Cobro> findCobrosEnMora(@Param("hoy") LocalDate hoy);
}
