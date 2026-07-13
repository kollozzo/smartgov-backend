package pe.edu.unjfsc.smartgovbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ActaArchivamientoRequest {

    private Integer idActa;

    @NotBlank(message = "El número de acta único es obligatorio")
    @Size(max = 20)
    private String nroActaUnico;

    public Integer getIdActa() {
        return idActa;
    }

    public void setIdActa(Integer idActa) {
        this.idActa = idActa;
    }

    @NotNull(message = "El ID de derivación es obligatorio")
    private Integer idDerivacion;

    @NotNull(message = "El ID de ubicación de archivo físico es obligatorio")
    private Integer idUbicacionArchivo;

    private LocalDateTime fechaHoraGuardado;

    private BigDecimal costoDigitalizacion;

    private BigDecimal costoArancelCustodia;

    private BigDecimal costoFinalProcesamiento;

    // Getters y Setters
    public String getNroActaUnico() {
        return nroActaUnico;
    }

    public void setNroActaUnico(String nroActaUnico) {
        this.nroActaUnico = nroActaUnico;
    }

    public Integer getIdDerivacion() {
        return idDerivacion;
    }

    public void setIdDerivacion(Integer idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    public Integer getIdUbicacionArchivo() {
        return idUbicacionArchivo;
    }

    public void setIdUbicacionArchivo(Integer idUbicacionArchivo) {
        this.idUbicacionArchivo = idUbicacionArchivo;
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
