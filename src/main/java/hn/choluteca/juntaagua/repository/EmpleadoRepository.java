package hn.choluteca.juntaagua.repository;

import hn.choluteca.juntaagua.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
    List<Empleado> findByEstadoEmpleado(String estadoEmpleado);
}
