package pe.edu.unjfsc.smartgovbackend.dto;

import jakarta.validation.Valid;
import pe.edu.unjfsc.smartgovbackend.entity.*;
import java.util.List;

public class SyncPushRequest {

    private @Valid List<Administrado> administrados;
    private @Valid List<AdministradoDireccionRequest> direcciones;
    private @Valid List<ExpedienteGeneral> expedientes;
    private @Valid List<DocumentoIngresadoRequest> documentos;
    private @Valid List<HojaRutaDerivacionRequest> derivaciones;
    private @Valid List<ActaArchivamientoRequest> actas;
    private @Valid List<Oficina> oficinas;
    private @Valid List<TipoDocumento> tiposDocumentos;
    private @Valid List<PersonalEspecialistaRequest> personal;
    private @Valid List<ArchivoFisicoCentral> ubicacionesFisicas;


    public List<Oficina> getOficinas() {
        return oficinas;
    }

    public void setOficinas(List<Oficina> oficinas) {
        this.oficinas = oficinas;
    }

    public List<TipoDocumento> getTiposDocumentos() {
        return tiposDocumentos;
    }

    public void setTiposDocumentos(List<TipoDocumento> tiposDocumentos) {
        this.tiposDocumentos = tiposDocumentos;
    }

    public List<PersonalEspecialistaRequest> getPersonal() {
        return personal;
    }

    public void setPersonal(List<PersonalEspecialistaRequest> personal) {
        this.personal = personal;
    }

    public List<ArchivoFisicoCentral> getUbicacionesFisicas() {
        return ubicacionesFisicas;
    }

    public void setUbicacionesFisicas(List<ArchivoFisicoCentral> ubicacionesFisicas) {
        this.ubicacionesFisicas = ubicacionesFisicas;
    }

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

