package pe.edu.unjfsc.smartgovbackend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AdministradoDireccionRequest {

    private Integer idDireccion;

    @NotNull(message = "El ID de administrado es obligatorio")
    private Integer idAdministrado;

    @Size(max = 50)
    private String tipoInmueble;

    @Size(max = 100)
    private String calle;

    @Size(max = 10)
    private String numero;

    @Size(max = 100)
    private String comunaDistrito;

    @Size(max = 50)
    private String ciudad;


    public Integer getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }

    public Integer getIdAdministrado() {
        return idAdministrado;
    }

    public void setIdAdministrado(Integer idAdministrado) {
        this.idAdministrado = idAdministrado;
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

