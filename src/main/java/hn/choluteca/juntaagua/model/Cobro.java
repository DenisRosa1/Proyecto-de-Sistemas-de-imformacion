package hn.choluteca.juntaagua.model;

import hn.choluteca.juntaagua.model.enums.EstadoCobro;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cobro")
public class Cobro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cobro")
    private Integer idCobro;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pegue", nullable = false)
    private Pegue pegue;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_tarifa", nullable = false)
    private Tarifa tarifa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_genera", nullable = false)
    private Usuario usuarioGenera;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_orden_reconexion")
    private OrdenCorte ordenReconexion;

    @Column(name = "numero_recibo", nullable = false, unique = true, length = 30)
    private String numeroRecibo;

    @Column(name = "periodo_anio", nullable = false)
    private Integer periodoAnio;

    @Column(name = "periodo_mes", nullable = false)
    private Integer periodoMes;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Column(name = "monto_cuota_fija", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoCuotaFija;

    @Column(name = "monto_mora", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoMora = BigDecimal.ZERO;

    @Column(name = "monto_reconexion", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoReconexion = BigDecimal.ZERO;

    @Column(name = "total_cobro", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCobro;

    @Column(name = "saldo_pendiente", nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoPendiente;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_cobro", nullable = false, length = 20)
    private EstadoCobro estadoCobro = EstadoCobro.PENDIENTE;

    public Integer getIdCobro() { return idCobro; }
    public void setIdCobro(Integer idCobro) { this.idCobro = idCobro; }

    public Pegue getPegue() { return pegue; }
    public void setPegue(Pegue pegue) { this.pegue = pegue; }

    public Tarifa getTarifa() { return tarifa; }
    public void setTarifa(Tarifa tarifa) { this.tarifa = tarifa; }

    public Usuario getUsuarioGenera() { return usuarioGenera; }
    public void setUsuarioGenera(Usuario usuarioGenera) { this.usuarioGenera = usuarioGenera; }

    public OrdenCorte getOrdenReconexion() { return ordenReconexion; }
    public void setOrdenReconexion(OrdenCorte ordenReconexion) { this.ordenReconexion = ordenReconexion; }

    public String getNumeroRecibo() { return numeroRecibo; }
    public void setNumeroRecibo(String numeroRecibo) { this.numeroRecibo = numeroRecibo; }

    public Integer getPeriodoAnio() { return periodoAnio; }
    public void setPeriodoAnio(Integer periodoAnio) { this.periodoAnio = periodoAnio; }

    public Integer getPeriodoMes() { return periodoMes; }
    public void setPeriodoMes(Integer periodoMes) { this.periodoMes = periodoMes; }

    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public BigDecimal getMontoCuotaFija() { return montoCuotaFija; }
    public void setMontoCuotaFija(BigDecimal montoCuotaFija) { this.montoCuotaFija = montoCuotaFija; }

    public BigDecimal getMontoMora() { return montoMora; }
    public void setMontoMora(BigDecimal montoMora) { this.montoMora = montoMora; }

    public BigDecimal getMontoReconexion() { return montoReconexion; }
    public void setMontoReconexion(BigDecimal montoReconexion) { this.montoReconexion = montoReconexion; }

    public BigDecimal getTotalCobro() { return totalCobro; }
    public void setTotalCobro(BigDecimal totalCobro) { this.totalCobro = totalCobro; }

    public BigDecimal getSaldoPendiente() { return saldoPendiente; }
    public void setSaldoPendiente(BigDecimal saldoPendiente) { this.saldoPendiente = saldoPendiente; }

    public EstadoCobro getEstadoCobro() { return estadoCobro; }
    public void setEstadoCobro(EstadoCobro estadoCobro) { this.estadoCobro = estadoCobro; }
}
