package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Abonado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AbonadoRepository extends JpaRepository<Abonado, Integer> {
    List<Abonado> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCaseOrIdentidadDniContainingIgnoreCase(
            String nombres, String apellidos, String dni);
    Optional<Abonado> findByIdentidadDni(String identidadDni);
}
