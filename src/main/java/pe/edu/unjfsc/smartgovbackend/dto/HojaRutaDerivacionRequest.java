package pe.edu.unjfsc.smartgovbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import pe.edu.unjfsc.smartgovbackend.enums.EstadoDerivacion;
import pe.edu.unjfsc.smartgovbackend.enums.PrioridadEnvio;

public class HojaRutaDerivacionRequest {

    private Integer idDerivacion;

    @NotBlank(message = "El código de barras de seguimiento es obligatorio")
    @Size(max = 20)
    private String codigoBarrasSeguimiento;

    public Integer getIdDerivacion() {
        return idDerivacion;
    }

    public void setIdDerivacion(Integer idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    @NotNull(message = "El ID de documento es obligatorio")
    private Integer idDocumento;

    @NotNull(message = "El ID de empleado asignado es obligatorio")
    private Integer idEmpleadoAsignado;

    @NotNull(message = "El ID de oficina de procedencia es obligatorio")
    private Integer idOficinaProcedencia;

    private LocalDateTime fechaHoraDespacho;

    private PrioridadEnvio prioridadEnvio;

    private LocalDateTime fechaHoraRecepcion;

    private String observacionesReceptor;

    private EstadoDerivacion estadoDerivacion;


    public String getCodigoBarrasSeguimiento() {
        return codigoBarrasSeguimiento;
    }

    public void setCodigoBarrasSeguimiento(String codigoBarrasSeguimiento) {
        this.codigoBarrasSeguimiento = codigoBarrasSeguimiento;
    }

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Integer getIdEmpleadoAsignado() {
        return idEmpleadoAsignado;
    }

    public void setIdEmpleadoAsignado(Integer idEmpleadoAsignado) {
        this.idEmpleadoAsignado = idEmpleadoAsignado;
    }

    public Integer getIdOficinaProcedencia() {
        return idOficinaProcedencia;
    }

    public void setIdOficinaProcedencia(Integer idOficinaProcedencia) {
        this.idOficinaProcedencia = idOficinaProcedencia;
    }

    public LocalDateTime getFechaHoraDespacho() {
        return fechaHoraDespacho;
    }

    public void setFechaHoraDespacho(LocalDateTime fechaHoraDespacho) {
        this.fechaHoraDespacho = fechaHoraDespacho;
    }

    public PrioridadEnvio getPrioridadEnvio() {
        return prioridadEnvio;
    }

    public void setPrioridadEnvio(PrioridadEnvio prioridadEnvio) {
        this.prioridadEnvio = prioridadEnvio;
    }

    public LocalDateTime getFechaHoraRecepcion() {
        return fechaHoraRecepcion;
    }

    public void setFechaHoraRecepcion(LocalDateTime fechaHoraRecepcion) {
        this.fechaHoraRecepcion = fechaHoraRecepcion;
    }

    public String getObservacionesReceptor() {
        return observacionesReceptor;
    }

    public void setObservacionesReceptor(String observacionesReceptor) {
        this.observacionesReceptor = observacionesReceptor;
    }

    public EstadoDerivacion getEstadoDerivacion() {
        return estadoDerivacion;
    }

    public void setEstadoDerivacion(EstadoDerivacion estadoDerivacion) {
        this.estadoDerivacion = estadoDerivacion;
    }
}

