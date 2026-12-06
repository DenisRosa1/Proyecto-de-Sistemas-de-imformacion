package hn.choluteca.juntaagua.security;

import hn.choluteca.juntaagua.model.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final Usuario usuario;

    public CustomUserDetails(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Integer getIdUsuario() {
        return usuario.getIdUsuario();
    }

    public String getNombreCompleto() {
        return usuario.getNombreCompleto();
    }

    public String getNombreRol() {
        return usuario.getRol().getNombreRol();
    }

    public Integer getIdAbonado() {
        return usuario.getAbonado() != null ? usuario.getAbonado().getIdAbonado() : null;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getRol().getNombreRol()));
    }

    @Override
    public String getPassword() {
        return usuario.getClaveHash();
    }

    @Override
    public String getUsername() {
        return usuario.getNombreUsuario();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return "ACTIVO".equalsIgnoreCase(usuario.getEstadoUsuario());
    }
}
