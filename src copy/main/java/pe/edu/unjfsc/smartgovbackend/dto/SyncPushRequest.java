package pe.edu.unjfsc.smartgovbackend.dto;

import pe.edu.unjfsc.smartgovbackend.entity.*;
import java.util.List;

public class SyncPushRequest {

    private List<Administrado> administrados;
    private List<AdministradoDireccionRequest> direcciones;
    private List<ExpedienteGeneral> expedientes;
    private List<DocumentoIngresadoRequest> documentos;
    private List<HojaRutaDerivacionRequest> derivaciones;
    private List<ActaArchivamientoRequest> actas;

    // Getters y Setters
    public List<Administrado> getAdministrados() {
        return administrados;
    }

    public void setAdministrados(List<Administrado> administrados) {
        this.administrados = administrados;
    }

    public List<AdministradoDireccionRequest> getDirecciones() {
        return direcciones;
    }

    public void setDirecciones(List<AdministradoDireccionRequest> direcciones) {
        this.direcciones = direcciones;
    }

    public List<ExpedienteGeneral> getExpedientes() {
        return expedientes;
    }

    public void setExpedientes(List<ExpedienteGeneral> expedientes) {
        this.expedientes = expedientes;
    }

    public List<DocumentoIngresadoRequest> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoIngresadoRequest> documentos) {
        this.documentos = documentos;
    }

    public List<HojaRutaDerivacionRequest> getDerivaciones() {
        return derivaciones;
    }

    public void setDerivaciones(List<HojaRutaDerivacionRequest> derivaciones) {
        this.derivaciones = derivaciones;
    }

    public List<ActaArchivamientoRequest> getActas() {
        return actas;
    }

    public void setActas(List<ActaArchivamientoRequest> actas) {
        this.actas = actas;
    }
}
