package hn.choluteca.juntaagua.model;

import hn.choluteca.juntaagua.model.enums.CategoriaTarifa;
import hn.choluteca.juntaagua.model.enums.EstadoTarifa;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tarifa")
public class Tarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tarifa")
    private Integer idTarifa;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_tarifa", nullable = false, length = 20)
    private CategoriaTarifa categoriaTarifa;

    @Column(name = "nombre_tarifa", nullable = false, length = 80)
    private String nombreTarifa;

    @Column(name = "cuota_fija", nullable = false, precision = 10, scale = 2)
    private BigDecimal cuotaFija;

    @Column(name = "recargo_mora_porcentaje", nullable = false, precision = 5, scale = 2)
    private BigDecimal recargoMoraPorcentaje;

    @Column(name = "limite_dias_corte", nullable = false)
    private Integer limiteDiasCorte;

    @Column(name = "costo_reconexion", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoReconexion;

    @Column(name = "fecha_inicio_vigencia", nullable = false)
    private LocalDate fechaInicioVigencia;

    @Column(name = "fecha_fin_vigencia")
    private LocalDate fechaFinVigencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_tarifa", nullable = false, length = 20)
    private EstadoTarifa estadoTarifa = EstadoTarifa.VIGENTE;

    public Integer getIdTarifa() { return idTarifa; }
    public void setIdTarifa(Integer idTarifa) { this.idTarifa = idTarifa; }

    public CategoriaTarifa getCategoriaTarifa() { return categoriaTarifa; }
    public void setCategoriaTarifa(CategoriaTarifa categoriaTarifa) { this.categoriaTarifa = categoriaTarifa; }

    public String getNombreTarifa() { return nombreTarifa; }
    public void setNombreTarifa(String nombreTarifa) { this.nombreTarifa = nombreTarifa; }

    public BigDecimal getCuotaFija() { return cuotaFija; }
    public void setCuotaFija(BigDecimal cuotaFija) { this.cuotaFija = cuotaFija; }

    public BigDecimal getRecargoMoraPorcentaje() { return recargoMoraPorcentaje; }
    public void setRecargoMoraPorcentaje(BigDecimal recargoMoraPorcentaje) { this.recargoMoraPorcentaje = recargoMoraPorcentaje; }

    public Integer getLimiteDiasCorte() { return limiteDiasCorte; }
    public void setLimiteDiasCorte(Integer limiteDiasCorte) { this.limiteDiasCorte = limiteDiasCorte; }

    public BigDecimal getCostoReconexion() { return costoReconexion; }
    public void setCostoReconexion(BigDecimal costoReconexion) { this.costoReconexion = costoReconexion; }

    public LocalDate getFechaInicioVigencia() { return fechaInicioVigencia; }
    public void setFechaInicioVigencia(LocalDate fechaInicioVigencia) { this.fechaInicioVigencia = fechaInicioVigencia; }

    public LocalDate getFechaFinVigencia() { return fechaFinVigencia; }
    public void setFechaFinVigencia(LocalDate fechaFinVigencia) { this.fechaFinVigencia = fechaFinVigencia; }

    public EstadoTarifa getEstadoTarifa() { return estadoTarifa; }
    public void setEstadoTarifa(EstadoTarifa estadoTarifa) { this.estadoTarifa = estadoTarifa; }
}
