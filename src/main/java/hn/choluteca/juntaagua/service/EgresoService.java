package hn.choluteca.juntaagua.service;

import hn.choluteca.juntaagua.model.CategoriaEgreso;
import hn.choluteca.juntaagua.model.Egreso;
import hn.choluteca.juntaagua.model.Empleado;
import hn.choluteca.juntaagua.model.Usuario;
import hn.choluteca.juntaagua.repository.CategoriaEgresoRepository;
import hn.choluteca.juntaagua.repository.EgresoRepository;
import hn.choluteca.juntaagua.repository.EmpleadoRepository;
import hn.choluteca.juntaagua.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EgresoService {

    private final EgresoRepository egresoRepository;
    private final CategoriaEgresoRepository categoriaRepository;
    private final EmpleadoRepository empleadoRepository;
    private final UsuarioRepository usuarioRepository;

    public EgresoService(EgresoRepository egresoRepository, CategoriaEgresoRepository categoriaRepository,
                         EmpleadoRepository empleadoRepository, UsuarioRepository usuarioRepository) {
        this.egresoRepository = egresoRepository;
        this.categoriaRepository = categoriaRepository;
        this.empleadoRepository = empleadoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Egreso> listarTodosEgresos() {
        return egresoRepository.findAllByOrderByFechaEgresoDescIdEgresoDesc();
    }

    public List<CategoriaEgreso> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    @Transactional
    public Egreso registrarEgreso(Egreso egreso, Integer idUsuarioRegistro) {
        Usuario usuario = usuarioRepository.findById(idUsuarioRegistro)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        egreso.setUsuarioRegistro(usuario);
        return egresoRepository.save(egreso);
    }

    @Transactional
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }
}
