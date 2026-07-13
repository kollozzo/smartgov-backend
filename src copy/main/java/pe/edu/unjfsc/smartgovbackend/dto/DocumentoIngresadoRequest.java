package pe.edu.unjfsc.smartgovbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class DocumentoIngresadoRequest {

    private Integer idDocumento;

    @NotBlank(message = "El número de documento único es obligatorio")
    @Size(max = 30)
    private String nroDocumentoUnico;

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    @NotNull(message = "El ID de expediente es obligatorio")
    private Integer idExpediente;

    @NotNull(message = "El ID de tipo de documento es obligatorio")
    private Integer idTipoDocumento;

    @NotNull(message = "El ID de administrado es obligatorio")
    private Integer idAdministrado;

    @NotNull(message = "La cantidad de folios es obligatoria")
    private Integer cantidadFolios;

    private LocalDateTime fechaHoraRecepcion;

    // Getters y Setters
    public String getNroDocumentoUnico() {
        return nroDocumentoUnico;
    }

    public void setNroDocumentoUnico(String nroDocumentoUnico) {
        this.nroDocumentoUnico = nroDocumentoUnico;
    }

    public Integer getIdExpediente() {
        return idExpediente;
    }

    public void setIdExpediente(Integer idExpediente) {
        this.idExpediente = idExpediente;
    }

    public Integer getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(Integer idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public Integer getIdAdministrado() {
        return idAdministrado;
    }

    public void setIdAdministrado(Integer idAdministrado) {
        this.idAdministrado = idAdministrado;
    }

    public Integer getCantidadFolios() {
        return cantidadFolios;
    }

    public void setCantidadFolios(Integer cantidadFolios) {
        this.cantidadFolios = cantidadFolios;
    }

    public LocalDateTime getFechaHoraRecepcion() {
        return fechaHoraRecepcion;
    }

    public void setFechaHoraRecepcion(LocalDateTime fechaHoraRecepcion) {
        this.fechaHoraRecepcion = fechaHoraRecepcion;
    }
}
