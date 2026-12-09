package hn.choluteca.juntaagua.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/registro/**")
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/login", "/registro/**", "/error").permitAll()
                        .requestMatchers("/bitacora/**", "/usuarios/**").hasRole("ADMINISTRADOR")
                        .requestMatchers("/tarifas/**").hasAnyRole("ADMINISTRADOR", "TESORERO")
                        .requestMatchers("/abonados/**", "/pegues/**").hasAnyRole("ADMINISTRADOR", "TESORERO")
                        .requestMatchers("/cobros/**", "/pagos/**").hasAnyRole("ADMINISTRADOR", "TESORERO", "ABONADO")
                        .requestMatchers("/egresos/**", "/empleados/**").hasAnyRole("ADMINISTRADOR", "TESORERO")
                        .requestMatchers("/ordenes/**").hasAnyRole("ADMINISTRADOR", "TESORERO", "FONTANERO")
                        .requestMatchers("/reportes/**").hasAnyRole("ADMINISTRADOR", "TESORERO", "FONTANERO")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/acceso-denegado")
                );

        return http.build();
    }
}