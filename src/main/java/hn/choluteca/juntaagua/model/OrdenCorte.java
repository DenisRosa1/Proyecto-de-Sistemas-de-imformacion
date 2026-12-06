package hn.choluteca.juntaagua.model;

import hn.choluteca.juntaagua.model.enums.EstadoOrden;
import hn.choluteca.juntaagua.model.enums.TipoOrden;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "orden_corte")
public class OrdenCorte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden")
    private Integer idOrden;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pegue", nullable = false)
    private Pegue pegue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_aprueba", nullable = false)
    private Usuario usuarioAprueba;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_ejecuta")
    private Usuario usuarioEjecuta;

    @Column(name = "numero_orden", nullable = false, unique = true, length = 30)
    private String numeroOrden;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_orden", nullable = false, length = 20)
    private TipoOrden tipoOrden;

    @Column(name = "dias_atraso", nullable = false)
    private Integer diasAtraso = 0;

    @Column(name = "saldo_mora_al_emitir", nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoMoraAlEmitir = BigDecimal.ZERO;

    @Column(name = "monto_reconexion", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoReconexion = BigDecimal.ZERO;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision = LocalDate.now();

    @Column(name = "fecha_notificacion")
    private LocalDate fechaNotificacion;

    @Column(name = "fecha_ejecucion")
    private LocalDate fechaEjecucion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_orden", nullable = false, length = 20)
    private EstadoOrden estadoOrden = EstadoOrden.PENDIENTE;

    @Column(name = "observacion", length = 255)
    private String observacion;

    public Integer getIdOrden() { return idOrden; }
    public void setIdOrden(Integer idOrden) { this.idOrden = idOrden; }

    public Pegue getPegue() { return pegue; }
    public void setPegue(Pegue pegue) { this.pegue = pegue; }

    public Usuario getUsuarioAprueba() { return usuarioAprueba; }
    public void setUsuarioAprueba(Usuario usuarioAprueba) { this.usuarioAprueba = usuarioAprueba; }

    public Usuario getUsuarioEjecuta() { return usuarioEjecuta; }
    public void setUsuarioEjecuta(Usuario usuarioEjecuta) { this.usuarioEjecuta = usuarioEjecuta; }

    public String getNumeroOrden() { return numeroOrden; }
    public void setNumeroOrden(String numeroOrden) { this.numeroOrden = numeroOrden; }

    public TipoOrden getTipoOrden() { return tipoOrden; }
    public void setTipoOrden(TipoOrden tipoOrden) { this.tipoOrden = tipoOrden; }

    public Integer getDiasAtraso() { return diasAtraso; }
    public void setDiasAtraso(Integer diasAtraso) { this.diasAtraso = diasAtraso; }

    public BigDecimal getSaldoMoraAlEmitir() { return saldoMoraAlEmitir; }
    public void setSaldoMoraAlEmitir(BigDecimal saldoMoraAlEmitir) { this.saldoMoraAlEmitir = saldoMoraAlEmitir; }

    public BigDecimal getMontoReconexion() { return montoReconexion; }
    public void setMontoReconexion(BigDecimal montoReconexion) { this.montoReconexion = montoReconexion; }

    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }

    public LocalDate getFechaNotificacion() { return fechaNotificacion; }
    public void setFechaNotificacion(LocalDate fechaNotificacion) { this.fechaNotificacion = fechaNotificacion; }

    public LocalDate getFechaEjecucion() { return fechaEjecucion; }
    public void setFechaEjecucion(LocalDate fechaEjecucion) { this.fechaEjecucion = fechaEjecucion; }

    public EstadoOrden getEstadoOrden() { return estadoOrden; }
    public void setEstadoOrden(EstadoOrden estadoOrden) { this.estadoOrden = estadoOrden; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
}
