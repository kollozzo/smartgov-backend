package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import pe.edu.unjfsc.smartgovbackend.enums.EstadoExpediente;

@Entity
@Table(name = "expedientes_generales")
public class ExpedienteGeneral implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_expediente")
    private Integer idExpediente;

    @Column(name = "nro_expediente_anual", length = 20, nullable = false)
    private String nroExpedienteAnual;

    @Column(name = "fecha_hora_apertura", nullable = false)
    private LocalDateTime fechaHoraApertura;

    @Lob
    @Column(name = "asunto_general", columnDefinition = "TEXT")
    private String asuntoGeneral;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_global", length = 50, nullable = false)
    private EstadoExpediente estadoGlobal;


    public ExpedienteGeneral() {}

    public ExpedienteGeneral(Integer idExpediente, String nroExpedienteAnual, LocalDateTime fechaHoraApertura, String asuntoGeneral, EstadoExpediente estadoGlobal) {
        this.idExpediente = idExpediente;
        this.nroExpedienteAnual = nroExpedienteAnual;
        this.fechaHoraApertura = fechaHoraApertura;
        this.asuntoGeneral = asuntoGeneral;
        this.estadoGlobal = estadoGlobal;
    }


    public Integer getIdExpediente() {
        return idExpediente;
    }

    public void setIdExpediente(Integer idExpediente) {
        this.idExpediente = idExpediente;
    }

    public String getNroExpedienteAnual() {
        return nroExpedienteAnual;
    }

    public void setNroExpedienteAnual(String nroExpedienteAnual) {
        this.nroExpedienteAnual = nroExpedienteAnual;
    }

    public LocalDateTime getFechaHoraApertura() {
        return fechaHoraApertura;
    }

    public void setFechaHoraApertura(LocalDateTime fechaHoraApertura) {
        this.fechaHoraApertura = fechaHoraApertura;
    }

    public String getAsuntoGeneral() {
        return asuntoGeneral;
    }

    public void setAsuntoGeneral(String asuntoGeneral) {
        this.asuntoGeneral = asuntoGeneral;
    }

    public EstadoExpediente getEstadoGlobal() {
        return estadoGlobal;
    }

    public void setEstadoGlobal(EstadoExpediente estadoGlobal) {
        this.estadoGlobal = estadoGlobal;
    }
}

