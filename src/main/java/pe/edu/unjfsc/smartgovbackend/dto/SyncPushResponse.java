package pe.edu.unjfsc.smartgovbackend.dto;

import pe.edu.unjfsc.smartgovbackend.entity.*;
import java.util.List;

public class SyncPushResponse {

    private String status;
    private List<Administrado> administrados;
    private List<AdministradoDireccion> direcciones;
    private List<ExpedienteGeneral> expedientes;
    private List<DocumentoIngresado> documentos;
    private List<HojaRutaDerivacion> derivaciones;
    private List<ActaArchivamiento> actas;
    private List<Oficina> oficinas;
    private List<TipoDocumento> tiposDocumentos;
    private List<PersonalEspecialista> personal;
    private List<ArchivoFisicoCentral> ubicacionesFisicas;

    public SyncPushResponse(String status, List<Administrado> administrados, List<AdministradoDireccion> direcciones,
                            List<ExpedienteGeneral> expedientes, List<DocumentoIngresado> documentos,
                            List<HojaRutaDerivacion> derivaciones, List<ActaArchivamiento> actas,
                            List<Oficina> oficinas, List<TipoDocumento> tiposDocumentos,
                            List<PersonalEspecialista> personal, List<ArchivoFisicoCentral> ubicacionesFisicas) {
        this.status = status;
        this.administrados = administrados;
        this.direcciones = direcciones;
        this.expedientes = expedientes;
        this.documentos = documentos;
        this.derivaciones = derivaciones;
        this.actas = actas;
        this.oficinas = oficinas;
        this.tiposDocumentos = tiposDocumentos;
        this.personal = personal;
        this.ubicacionesFisicas = ubicacionesFisicas;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Administrado> getAdministrados() {
        return administrados;
    }

    public void setAdministrados(List<Administrado> administrados) {
        this.administrados = administrados;
    }

    public List<AdministradoDireccion> getDirecciones() {
        return direcciones;
    }

    public void setDirecciones(List<AdministradoDireccion> direcciones) {
        this.direcciones = direcciones;
    }

    public List<ExpedienteGeneral> getExpedientes() {
        return expedientes;
    }

    public void setExpedientes(List<ExpedienteGeneral> expedientes) {
        this.expedientes = expedientes;
    }

    public List<DocumentoIngresado> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoIngresado> documentos) {
        this.documentos = documentos;
    }

    public List<HojaRutaDerivacion> getDerivaciones() {
        return derivaciones;
    }

    public void setDerivaciones(List<HojaRutaDerivacion> derivaciones) {
        this.derivaciones = derivaciones;
    }

    public List<ActaArchivamiento> getActas() {
        return actas;
    }

    public void setActas(List<ActaArchivamiento> actas) {
        this.actas = actas;
    }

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

    public List<PersonalEspecialista> getPersonal() {
        return personal;
    }

    public void setPersonal(List<PersonalEspecialista> personal) {
        this.personal = personal;
    }

    public List<ArchivoFisicoCentral> getUbicacionesFisicas() {
        return ubicacionesFisicas;
    }

    public void setUbicacionesFisicas(List<ArchivoFisicoCentral> ubicacionesFisicas) {
        this.ubicacionesFisicas = ubicacionesFisicas;
    }
}

