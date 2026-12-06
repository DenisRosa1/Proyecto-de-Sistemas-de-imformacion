package hn.choluteca.juntaagua.model;

import hn.choluteca.juntaagua.model.enums.CategoriaTarifa;
import hn.choluteca.juntaagua.model.enums.EstadoGeneral;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pegue")
public class Pegue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pegue")
    private Integer idPegue;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_abonado", nullable = false)
    private Abonado abonado;

    @Column(name = "codigo_pegue", nullable = false, unique = true, length = 30)
    private String codigoPegue;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_tarifa", nullable = false, length = 20)
    private CategoriaTarifa categoriaTarifa;

    @Column(name = "direccion_instalacion", nullable = false, length = 200)
    private String direccionInstalacion;

    @Column(name = "fecha_conexion", nullable = false)
    private LocalDate fechaConexion = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pegue", nullable = false, length = 20)
    private EstadoGeneral estadoPegue = EstadoGeneral.ACTIVO;

    public Integer getIdPegue() { return idPegue; }
    public void setIdPegue(Integer idPegue) { this.idPegue = idPegue; }

    public Abonado getAbonado() { return abonado; }
    public void setAbonado(Abonado abonado) { this.abonado = abonado; }

    public String getCodigoPegue() { return codigoPegue; }
    public void setCodigoPegue(String codigoPegue) { this.codigoPegue = codigoPegue; }

    public CategoriaTarifa getCategoriaTarifa() { return categoriaTarifa; }
    public void setCategoriaTarifa(CategoriaTarifa categoriaTarifa) { this.categoriaTarifa = categoriaTarifa; }

    public String getDireccionInstalacion() { return direccionInstalacion; }
    public void setDireccionInstalacion(String direccionInstalacion) { this.direccionInstalacion = direccionInstalacion; }

    public LocalDate getFechaConexion() { return fechaConexion; }
    public void setFechaConexion(LocalDate fechaConexion) { this.fechaConexion = fechaConexion; }

    public EstadoGeneral getEstadoPegue() { return estadoPegue; }
    public void setEstadoPegue(EstadoGeneral estadoPegue) { this.estadoPegue = estadoPegue; }
}
