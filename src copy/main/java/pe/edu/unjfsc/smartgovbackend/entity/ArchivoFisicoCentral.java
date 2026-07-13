package pe.edu.unjfsc.smartgovbackend.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "archivo_fisico_central")
public class ArchivoFisicoCentral implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ubicacion")
    private Integer idUbicacion;

    @Column(name = "codigo_almacen", length = 20, nullable = false)
    private String codigoAlmacen;

    @Column(name = "nro_pabellon", nullable = false)
    private Integer nroPabellon;

    @Column(name = "nro_estante", nullable = false)
    private Integer nroEstante;

    @Column(name = "nro_caja_fisica", nullable = false)
    private Integer nroCajaFisica;

    // Constructores
    public ArchivoFisicoCentral() {}

    public ArchivoFisicoCentral(Integer idUbicacion, String codigoAlmacen, Integer nroPabellon, Integer nroEstante, Integer nroCajaFisica) {
        this.idUbicacion = idUbicacion;
        this.codigoAlmacen = codigoAlmacen;
        this.nroPabellon = nroPabellon;
        this.nroEstante = nroEstante;
        this.nroCajaFisica = nroCajaFisica;
    }

    // Getters y Setters
    public Integer getIdUbicacion() {
        return idUbicacion;
    }

    public void setIdUbicacion(Integer idUbicacion) {
        this.idUbicacion = idUbicacion;
    }

    public String getCodigoAlmacen() {
        return codigoAlmacen;
    }

    public void setCodigoAlmacen(String codigoAlmacen) {
        this.codigoAlmacen = codigoAlmacen;
    }

    public Integer getNroPabellon() {
        return nroPabellon;
    }

    public void setNroPabellon(Integer nroPabellon) {
        this.nroPabellon = nroPabellon;
    }

    public Integer getNroEstante() {
        return nroEstante;
    }

    public void setNroEstante(Integer nroEstante) {
        this.nroEstante = nroEstante;
    }

    public Integer getNroCajaFisica() {
        return nroCajaFisica;
    }

    public void setNroCajaFisica(Integer nroCajaFisica) {
        this.nroCajaFisica = nroCajaFisica;
    }
}
