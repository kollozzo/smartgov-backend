package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "oficinas")
public class Oficina implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_oficina")
    private Integer idOficina;

    @Column(name = "codigo_oficina", length = 15, nullable = false)
    private String codigoOficina;

    @Column(name = "siglas_oficiales", length = 10, nullable = false)
    private String siglasOficiales;

    @Column(name = "nombre_unitad", length = 100, nullable = false)
    private String nombreUnidad;

    // Constructores
    public Oficina() {}

    public Oficina(Integer idOficina, String codigoOficina, String siglasOficiales, String nombreUnidad) {
        this.idOficina = idOficina;
        this.codigoOficina = codigoOficina;
        this.siglasOficiales = siglasOficiales;
        this.nombreUnidad = nombreUnidad;
    }

    // Getters y Setters
    public Integer getIdOficina() {
        return idOficina;
    }

    public void setIdOficina(Integer idOficina) {
        this.idOficina = idOficina;
    }

    public String getCodigoOficina() {
        return codigoOficina;
    }

    public void setCodigoOficina(String codigoOficina) {
        this.codigoOficina = codigoOficina;
    }

    public String getSiglasOficiales() {
        return siglasOficiales;
    }

    public void setSiglasOficiales(String siglasOficiales) {
        this.siglasOficiales = siglasOficiales;
    }

    public String getNombreUnidad() {
        return nombreUnidad;
    }

    public void setNombreUnidad(String nombreUnidad) {
        this.nombreUnidad = nombreUnidad;
    }
}
