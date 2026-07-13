package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "actas_archivamiento")
public class ActaArchivamiento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_acta")
    private Integer idActa;

    @Column(name = "nro_acta_unico", length = 20, nullable = false)
    private String nroActaUnico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_derivacion", nullable = false)
    private HojaRutaDerivacion derivacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ubicacion_archivo", nullable = false)
    private ArchivoFisicoCentral ubicacionArchivo;

    @Column(name = "fecha_hora_guardado", nullable = false)
    private LocalDateTime fechaHoraGuardado;

    @Column(name = "costo_digitalizacion", precision = 10, scale = 2)
    private BigDecimal costoDigitalizacion;

    @Column(name = "costo_arancel_custodia", precision = 10, scale = 2)
    private BigDecimal costoArancelCustodia;

    @Column(name = "costo_final_procesamiento", precision = 10, scale = 2)
    private BigDecimal costoFinalProcesamiento;

    // Constructores
    public ActaArchivamiento() {}

    public ActaArchivamiento(Integer idActa, String nroActaUnico, HojaRutaDerivacion derivacion, ArchivoFisicoCentral ubicacionArchivo, LocalDateTime fechaHoraGuardado, BigDecimal costoDigitalizacion, BigDecimal costoArancelCustodia, BigDecimal costoFinalProcesamiento) {
        this.idActa = idActa;
        this.nroActaUnico = nroActaUnico;
        this.derivacion = derivacion;
        this.ubicacionArchivo = ubicacionArchivo;
        this.fechaHoraGuardado = fechaHoraGuardado;
        this.costoDigitalizacion = costoDigitalizacion;
        this.costoArancelCustodia = costoArancelCustodia;
        this.costoFinalProcesamiento = costoFinalProcesamiento;
    }

    // Getters y Setters
    public Integer getIdActa() {
        return idActa;
    }

    public void setIdActa(Integer idActa) {
        this.idActa = idActa;
    }

    public String getNroActaUnico() {
        return nroActaUnico;
    }

    public void setNroActaUnico(String nroActaUnico) {
        this.nroActaUnico = nroActaUnico;
    }

    public HojaRutaDerivacion getDerivacion() {
        return derivacion;
    }

    public void setDerivacion(HojaRutaDerivacion derivacion) {
        this.derivacion = derivacion;
    }

    public ArchivoFisicoCentral getUbicacionArchivo() {
        return ubicacionArchivo;
    }

    public void setUbicacionArchivo(ArchivoFisicoCentral ubicacionArchivo) {
        this.ubicacionArchivo = ubicacionArchivo;
    }

    public LocalDateTime getFechaHoraGuardado() {
        return fechaHoraGuardado;
    }

    public void setFechaHoraGuardado(LocalDateTime fechaHoraGuardado) {
        this.fechaHoraGuardado = fechaHoraGuardado;
    }

    public BigDecimal getCostoDigitalizacion() {
        return costoDigitalizacion;
    }

    public void setCostoDigitalizacion(BigDecimal costoDigitalizacion) {
        this.costoDigitalizacion = costoDigitalizacion;
    }

    public BigDecimal getCostoArancelCustodia() {
        return costoArancelCustodia;
    }

    public void setCostoArancelCustodia(BigDecimal costoArancelCustodia) {
        this.costoArancelCustodia = costoArancelCustodia;
    }

    public BigDecimal getCostoFinalProcesamiento() {
        return costoFinalProcesamiento;
    }

    public void setCostoFinalProcesamiento(BigDecimal costoFinalProcesamiento) {
        this.costoFinalProcesamiento = costoFinalProcesamiento;
    }
}
