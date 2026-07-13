package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "administrados")
public class Administrado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_administrado")
    private Integer idAdministrado;

    @Column(name = "codigo_administrado", length = 20, nullable = false)
    private String codigoAdministrado;

    @Column(name = "dni_ruc", length = 15, nullable = false)
    private String dniRuc;

    @Column(name = "nombre_razon_social", length = 150, nullable = false)
    private String nombreRazonSocial;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "correo_notificaciones", length = 100)
    private String correoNotificaciones;

    // Constructores
    public Administrado() {}

    public Administrado(Integer idAdministrado, String codigoAdministrado, String dniRuc, String nombreRazonSocial, String telefono, String correoNotificaciones) {
        this.idAdministrado = idAdministrado;
        this.codigoAdministrado = codigoAdministrado;
        this.dniRuc = dniRuc;
        this.nombreRazonSocial = nombreRazonSocial;
        this.telefono = telefono;
        this.correoNotificaciones = correoNotificaciones;
    }

    // Getters y Setters
    public Integer getIdAdministrado() {
        return idAdministrado;
    }

    public void setIdAdministrado(Integer idAdministrado) {
        this.idAdministrado = idAdministrado;
    }

    public String getCodigoAdministrado() {
        return codigoAdministrado;
    }

    public void setCodigoAdministrado(String codigoAdministrado) {
        this.codigoAdministrado = codigoAdministrado;
    }

    public String getDniRuc() {
        return dniRuc;
    }

    public void setDniRuc(String dniRuc) {
        this.dniRuc = dniRuc;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreoNotificaciones() {
        return correoNotificaciones;
    }

    public void setCorreoNotificaciones(String correoNotificaciones) {
        this.correoNotificaciones = correoNotificaciones;
    }
}
