package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "hojas_ruta_derivaciones")
public class HojaRutaDerivacion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_derivacion")
    private Integer idDerivacion;

    @Column(name = "codigo_barras_seguimiento", length = 20, nullable = false)
    private String codigoBarrasSeguimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_documento", nullable = false)
    private DocumentoIngresado documento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado_asignado", nullable = false)
    private PersonalEspecialista empleadoAsignado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_oficina_procedencia", nullable = false)
    private Oficina oficinaProcedencia;

    @Column(name = "fecha_hora_despacho", nullable = false)
    private LocalDateTime fechaHoraDespacho;

    @Column(name = "prioridad_envio", length = 30)
    private String prioridadEnvio; // Representa el ENUM (e.g. ALTA, MEDIA, BAJA)

    @Column(name = "fecha_hora_recepcion")
    private LocalDateTime fechaHoraRecepcion;

    @Lob
    @Column(name = "observaciones_receptor", columnDefinition = "TEXT")
    private String observacionesReceptor;

    @Column(name = "estado_derivacion", length = 50)
    private String estadoDerivacion; // Representa el ENUM (e.g. EN_PROCESO, COMPLETADO)

    // Constructores
    public HojaRutaDerivacion() {}

    public HojaRutaDerivacion(Integer idDerivacion, String codigoBarrasSeguimiento, DocumentoIngresado documento, PersonalEspecialista empleadoAsignado, Oficina oficinaProcedencia, LocalDateTime fechaHoraDespacho, String prioridadEnvio, LocalDateTime fechaHoraRecepcion, String observacionesReceptor, String estadoDerivacion) {
        this.idDerivacion = idDerivacion;
        this.codigoBarrasSeguimiento = codigoBarrasSeguimiento;
        this.documento = documento;
        this.empleadoAsignado = empleadoAsignado;
        this.oficinaProcedencia = oficinaProcedencia;
        this.fechaHoraDespacho = fechaHoraDespacho;
        this.prioridadEnvio = prioridadEnvio;
        this.fechaHoraRecepcion = fechaHoraRecepcion;
        this.observacionesReceptor = observacionesReceptor;
        this.estadoDerivacion = estadoDerivacion;
    }

    // Getters y Setters
    public Integer getIdDerivacion() {
        return idDerivacion;
    }

    public void setIdDerivacion(Integer idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    public String getCodigoBarrasSeguimiento() {
        return codigoBarrasSeguimiento;
    }

    public void setCodigoBarrasSeguimiento(String codigoBarrasSeguimiento) {
        this.codigoBarrasSeguimiento = codigoBarrasSeguimiento;
    }

    public DocumentoIngresado getDocumento() {
        return documento;
    }

    public void setDocumento(DocumentoIngresado documento) {
        this.documento = documento;
    }

    public PersonalEspecialista getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEmpleadoAsignado(PersonalEspecialista empleadoAsignado) {
        this.empleadoAsignado = empleadoAsignado;
    }

    public Oficina getOficinaProcedencia() {
        return oficinaProcedencia;
    }

    public void setOficinaProcedencia(Oficina oficinaProcedencia) {
        this.oficinaProcedencia = oficinaProcedencia;
    }

    public LocalDateTime getFechaHoraDespacho() {
        return fechaHoraDespacho;
    }

    public void setFechaHoraDespacho(LocalDateTime fechaHoraDespacho) {
        this.fechaHoraDespacho = fechaHoraDespacho;
    }

    public String getPrioridadEnvio() {
        return prioridadEnvio;
    }

    public void setPrioridadEnvio(String prioridadEnvio) {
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

    public String getEstadoDerivacion() {
        return estadoDerivacion;
    }

    public void setEstadoDerivacion(String estadoDerivacion) {
        this.estadoDerivacion = estadoDerivacion;
    }
}
