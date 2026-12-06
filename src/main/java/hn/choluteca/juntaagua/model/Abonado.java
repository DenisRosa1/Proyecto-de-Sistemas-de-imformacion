package hn.choluteca.juntaagua.model;

import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "abonado")
public class Abonado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_abonado")
    private Integer idAbonado;

    @Column(name = "identidad_dni", nullable = false, unique = true, length = 20)
    private String identidadDni;

    @Column(name = "nombres", nullable = false, length = 80)
    private String nombres;

    @Column(name = "apellidos", nullable = false, length = 80)
    private String apellidos;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "direccion", nullable = false, length = 200)
    private String direccion;

    @Column(name = "comunidad_barrio", nullable = false, length = 100)
    private String comunidadBarrio;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_abonado", nullable = false, length = 20)
    private EstadoGeneral estadoAbonado = EstadoGeneral.ACTIVO;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro = LocalDate.now();

    public Integer getIdAbonado() { return idAbonado; }
    public void setIdAbonado(Integer idAbonado) { this.idAbonado = idAbonado; }

    public String getIdentidadDni() { return identidadDni; }
    public void setIdentidadDni(String identidadDni) { this.identidadDni = identidadDni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getComunidadBarrio() { return comunidadBarrio; }
    public void setComunidadBarrio(String comunidadBarrio) { this.comunidadBarrio = comunidadBarrio; }

    public EstadoGeneral getEstadoAbonado() { return estadoAbonado; }
    public void setEstadoAbonado(EstadoGeneral estadoAbonado) { this.estadoAbonado = estadoAbonado; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}
