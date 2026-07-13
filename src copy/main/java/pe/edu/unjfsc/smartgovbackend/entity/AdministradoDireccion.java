package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "administrado_direcciones")
public class AdministradoDireccion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion")
    private Integer idDireccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_administrado", nullable = false)
    private Administrado administrado;

    @Column(name = "tipo_inmueble", length = 50)
    private String tipoInmueble;

    @Column(name = "calle", length = 100)
    private String calle;

    @Column(name = "numero", length = 10)
    private String numero;

    @Column(name = "comuna_distrito", length = 100)
    private String comunaDistrito;

    @Column(name = "ciudad", length = 50)
    private String ciudad;

    // Constructores
    public AdministradoDireccion() {}

    public AdministradoDireccion(Integer idDireccion, Administrado administrado, String tipoInmueble, String calle, String numero, String comunaDistrito, String ciudad) {
        this.idDireccion = idDireccion;
        this.administrado = administrado;
        this.tipoInmueble = tipoInmueble;
        this.calle = calle;
        this.numero = numero;
        this.comunaDistrito = comunaDistrito;
        this.ciudad = ciudad;
    }

    // Getters y Setters
    public Integer getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }

    public Administrado getAdministrado() {
        return administrado;
    }

    public void setAdministrado(Administrado administrado) {
        this.administrado = administrado;
    }

    public String getTipoInmueble() {
        return tipoInmueble;
    }

    public void setTipoInmueble(String tipoInmueble) {
        this.tipoInmueble = tipoInmueble;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComunaDistrito() {
        return comunaDistrito;
    }

    public void setComunaDistrito(String comunaDistrito) {
        this.comunaDistrito = comunaDistrito;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
}
