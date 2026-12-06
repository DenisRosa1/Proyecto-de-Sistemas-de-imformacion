package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.BitacoraAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BitacoraAuditoriaRepository extends JpaRepository<BitacoraAuditoria, Integer> {
    List<BitacoraAuditoria> findTop200ByOrderByFechaEventoDescIdBitacoraDesc();
}
