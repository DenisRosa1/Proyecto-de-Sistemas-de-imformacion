package hn.choluteca.juntaagua.config;

import hn.choluteca.juntaagua.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Map<String, String> credencialesPrueba = Map.of(
                "rflores_admin", "admin123",
                "emaradiaga_tes", "tesorero123",
                "jalvarez_font", "fontanero123",
                "cmendoza", "abonado123"
        );

        credencialesPrueba.forEach((username, rawPassword) ->
            usuarioRepository.findByNombreUsuario(username).ifPresent(usuario -> {
                if (usuario.getClaveHash() != null && usuario.getClaveHash().contains("EjemploHash")) {
                    usuario.setClaveHash(passwordEncoder.encode(rawPassword));
                    usuarioRepository.save(usuario);
                    log.info("Contraseña BCrypt inicializada para el usuario de prueba: {}", username);
                }
            })
        );
    }
}
