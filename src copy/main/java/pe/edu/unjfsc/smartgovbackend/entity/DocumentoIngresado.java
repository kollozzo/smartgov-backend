package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "documentos_ingresados")
public class DocumentoIngresado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_documento")
    private Integer idDocumento;

    @Column(name = "nro_documento_unico", length = 30, nullable = false)
    private String nroDocumentoUnico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_expediente", nullable = false)
    private ExpedienteGeneral expediente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_documento", nullable = false)
    private TipoDocumento tipoDocumento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_administrado", nullable = false)
    private Administrado administrado;

    @Column(name = "cantidad_folios", nullable = false)
    private Integer cantidadFolios;

    @Column(name = "fecha_hora_recepcion", nullable = false)
    private LocalDateTime fechaHoraRecepcion;

    // Constructores
    public DocumentoIngresado() {}

    public DocumentoIngresado(Integer idDocumento, String nroDocumentoUnico, ExpedienteGeneral expediente, TipoDocumento tipoDocumento, Administrado administrado, Integer cantidadFolios, LocalDateTime fechaHoraRecepcion) {
        this.idDocumento = idDocumento;
        this.nroDocumentoUnico = nroDocumentoUnico;
        this.expediente = expediente;
        this.tipoDocumento = tipoDocumento;
        this.administrado = administrado;
        this.cantidadFolios = cantidadFolios;
        this.fechaHoraRecepcion = fechaHoraRecepcion;
    }

    // Getters y Setters
    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public String getNroDocumentoUnico() {
        return nroDocumentoUnico;
    }

    public void setNroDocumentoUnico(String nroDocumentoUnico) {
        this.nroDocumentoUnico = nroDocumentoUnico;
    }

    public ExpedienteGeneral getExpediente() {
        return expediente;
    }

    public void setExpediente(ExpedienteGeneral expediente) {
        this.expediente = expediente;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Administrado getAdministrado() {
        return administrado;
    }

    public void setAdministrado(Administrado administrado) {
        this.administrado = administrado;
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
