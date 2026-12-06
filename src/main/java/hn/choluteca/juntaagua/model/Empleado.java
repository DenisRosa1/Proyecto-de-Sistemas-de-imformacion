package hn.choluteca.juntaagua.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empleado")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Integer idEmpleado;

    @Column(name = "identidad_dni", nullable = false, unique = true, length = 20)
    private String identidadDni;

    @Column(name = "nombres", nullable = false, length = 80)
    private String nombres;

    @Column(name = "apellidos", nullable = false, length = 80)
    private String apellidos;

    @Column(name = "cargo", nullable = false, length = 60)
    private String cargo;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "pago_mensual", nullable = false, precision = 10, scale = 2)
    private BigDecimal pagoMensual;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso = LocalDate.now();

    @Column(name = "estado_empleado", nullable = false, length = 20)
    private String estadoEmpleado = "ACTIVO";

    public Integer getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(Integer idEmpleado) { this.idEmpleado = idEmpleado; }

    public String getIdentidadDni() { return identidadDni; }
    public void setIdentidadDni(String identidadDni) { this.identidadDni = identidadDni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public BigDecimal getPagoMensual() { return pagoMensual; }
    public void setPagoMensual(BigDecimal pagoMensual) { this.pagoMensual = pagoMensual; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public String getEstadoEmpleado() { return estadoEmpleado; }
    public void setEstadoEmpleado(String estadoEmpleado) { this.estadoEmpleado = estadoEmpleado; }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}
