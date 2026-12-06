package hn.choluteca.juntaagua.controller;

import hn.choluteca.juntaagua.model.Abonado;
import hn.choluteca.juntaagua.model.Rol;
import hn.choluteca.juntaagua.model.Usuario;
import hn.choluteca.juntaagua.repository.AbonadoRepository;
import hn.choluteca.juntaagua.repository.RolRepository;
import hn.choluteca.juntaagua.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final AbonadoRepository abonadoRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistroController(AbonadoRepository abonadoRepository, UsuarioRepository usuarioRepository,
                              RolRepository rolRepository, PasswordEncoder passwordEncoder) {
        this.abonadoRepository = abonadoRepository;
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String mostrarFormulario() {
        return "registro";
    }

    @PostMapping
    public String registrarAbonado(@RequestParam String identidadDni,
                                   @RequestParam String nombreUsuario,
                                   @RequestParam String clave,
                                   RedirectAttributes redirect) {
        if (usuarioRepository.findByNombreUsuario(nombreUsuario).isPresent()) {
            redirect.addFlashAttribute("error", "El nombre de usuario ya está en uso.");
            return "redirect:/registro";
        }

        Abonado abonado = abonadoRepository.findByIdentidadDni(identidadDni.trim()).orElse(null);
        if (abonado == null) {
            redirect.addFlashAttribute("error", "No se encontró ningún abonado registrado con el DNI: " + identidadDni);
            return "redirect:/registro";
        }

        Rol rolAbonado = rolRepository.findByNombreRol("ABONADO")
                .orElseThrow(() -> new IllegalStateException("Rol ABONADO no configurado en la base de datos."));

        Usuario nuevo = new Usuario();
        nuevo.setRol(rolAbonado);
        nuevo.setAbonado(abonado);
        nuevo.setNombreCompleto(abonado.getNombreCompleto());
        nuevo.setNombreUsuario(nombreUsuario.trim());
        nuevo.setClaveHash(passwordEncoder.encode(clave));
        nuevo.setEstadoUsuario("ACTIVO");

        usuarioRepository.save(nuevo);
        redirect.addFlashAttribute("exito", "Cuenta creada exitosamente. Ya puedes iniciar sesión.");
        return "redirect:/login";
    }
}
