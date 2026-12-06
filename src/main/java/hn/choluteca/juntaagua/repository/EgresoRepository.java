package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Egreso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface EgresoRepository extends JpaRepository<Egreso, Integer> {
    List<Egreso> findAllByOrderByFechaEgresoDescIdEgresoDesc();

    @Query("SELECT COALESCE(SUM(e.monto), 0) FROM Egreso e WHERE YEAR(e.fechaEgreso) = :anio AND MONTH(e.fechaEgreso) = :mes")
    BigDecimal sumEgresosPorMes(@Param("anio") int anio, @Param("mes") int mes);

    @Query("SELECT e FROM Egreso e WHERE YEAR(e.fechaEgreso) = :anio AND MONTH(e.fechaEgreso) = :mes ORDER BY e.fechaEgreso DESC")
    List<Egreso> findByAnioAndMes(@Param("anio") int anio, @Param("mes") int mes);
}
