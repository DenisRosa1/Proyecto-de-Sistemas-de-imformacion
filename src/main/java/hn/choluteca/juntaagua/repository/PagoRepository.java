package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Integer> {
    List<Pago> findAllByOrderByFechaPagoDescIdPagoDesc();
    List<Pago> findByCobroIdCobroOrderByFechaPagoDesc(Integer idCobro);

    @Query("SELECT COALESCE(SUM(p.montoPagado), 0) FROM Pago p WHERE YEAR(p.fechaPago) = :anio AND MONTH(p.fechaPago) = :mes")
    BigDecimal sumIngresosPorMes(@Param("anio") int anio, @Param("mes") int mes);

    @Query("SELECT p.cobro.tarifa.categoriaTarifa, p.formaPago, COUNT(p), COALESCE(SUM(p.montoPagado), 0) " +
           "FROM Pago p WHERE YEAR(p.fechaPago) = :anio AND MONTH(p.fechaPago) = :mes " +
           "GROUP BY p.cobro.tarifa.categoriaTarifa, p.formaPago")
    List<Object[]> findRecaudacionDesglosada(@Param("anio") int anio, @Param("mes") int mes);
}
