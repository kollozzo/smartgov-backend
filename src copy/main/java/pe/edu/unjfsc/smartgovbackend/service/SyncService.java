package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.dto.*;
import pe.edu.unjfsc.smartgovbackend.entity.*;
import pe.edu.unjfsc.smartgovbackend.repository.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SyncService {

    @Autowired private OficinaRepository oficinaRepo;
    @Autowired private PersonalEspecialistaRepository personalRepo;
    @Autowired private TipoDocumentoRepository tipoDocRepo;
    @Autowired private ArchivoFisicoCentralRepository archivoFisicoRepo;
    @Autowired private AdministradoRepository administradoRepo;
    @Autowired private AdministradoDireccionRepository direccionRepo;
    @Autowired private ExpedienteGeneralRepository expedienteRepo;
    @Autowired private DocumentoIngresadoRepository documentoRepo;
    @Autowired private HojaRutaDerivacionRepository derivacionRepo;
    @Autowired private ActaArchivamientoRepository actaRepo;

    @Autowired private AdministradoService administradoService;
    @Autowired private AdministradoDireccionService direccionService;
    @Autowired private ExpedienteGeneralService expedienteService;
    @Autowired private DocumentoIngresadoService documentoService;
    @Autowired private HojaRutaDerivacionService derivacionService;
    @Autowired private ActaArchivamientoService actaService;

    @Transactional(readOnly = true)
    public SyncPullResponse pullAllData() {
        SyncPullResponse response = new SyncPullResponse();
        
        // Catálogos
        response.setOficinas(oficinaRepo.findAll());
        response.setPersonal(personalRepo.findAll());
        response.setTiposDocumentos(tipoDocRepo.findAll());
        response.setUbicacionesFisicas(archivoFisicoRepo.findAll());
        
        // Transaccionales
        response.setAdministrados(administradoRepo.findAll());
        response.setDirecciones(direccionRepo.findAll());
        response.setExpedientes(expedienteRepo.findAll());
        response.setDocumentos(documentoRepo.findAll());
        response.setDerivaciones(derivacionRepo.findAll());
        response.setActas(actaRepo.findAll());
        
        return response;
    }

    @Transactional
    public SyncPushResponse pushClientData(SyncPushRequest request) {
        List<Administrado> administradosSincronizados = new ArrayList<>();
        List<AdministradoDireccion> direccionesSincronizadas = new ArrayList<>();
        List<ExpedienteGeneral> expedientesSincronizados = new ArrayList<>();
        List<DocumentoIngresado> documentosSincronizados = new ArrayList<>();
        List<HojaRutaDerivacion> derivacionesSincronizadas = new ArrayList<>();
        List<ActaArchivamiento> actasSincronizadas = new ArrayList<>();

        Map<Integer, Integer> administradoIdMap = new HashMap<>();
        Map<Integer, Integer> expedienteIdMap = new HashMap<>();
        Map<Integer, Integer> documentoIdMap = new HashMap<>();
        Map<Integer, Integer> derivacionIdMap = new HashMap<>();

        // 1. Sincronizar Administrados
        if (request.getAdministrados() != null) {
            for (Administrado adm : request.getAdministrados()) {
                Integer tempId = adm.getIdAdministrado();
                if (adm.getIdAdministrado() != null && adm.getIdAdministrado() > 0) {
                    Administrado saved = administradoService.actualizar(adm.getIdAdministrado(), adm);
                    administradosSincronizados.add(saved);
                    administradoIdMap.put(tempId, saved.getIdAdministrado());
                } else {
                    adm.setIdAdministrado(null); 
                    Administrado saved = administradoService.guardar(adm);
                    administradosSincronizados.add(saved);
                    if (tempId != null) {
                        administradoIdMap.put(tempId, saved.getIdAdministrado());
                    }
                }
            }
        }

        // 2. Sincronizar Direcciones de Administrados
        if (request.getDirecciones() != null) {
            for (AdministradoDireccionRequest dirReq : request.getDirecciones()) {
                AdministradoDireccion dir = new AdministradoDireccion();
                dir.setTipoInmueble(dirReq.getTipoInmueble());
                dir.setCalle(dirReq.getCalle());
                dir.setNumero(dirReq.getNumero());
                dir.setComunaDistrito(dirReq.getComunaDistrito());
                dir.setCiudad(dirReq.getCiudad());
                
                Integer parentId = administradoIdMap.getOrDefault(dirReq.getIdAdministrado(), dirReq.getIdAdministrado());
                direccionesSincronizadas.add(direccionService.guardar(dir, parentId));
            }
        }

        // 3. Sincronizar Expedientes Generales
        if (request.getExpedientes() != null) {
            for (ExpedienteGeneral exp : request.getExpedientes()) {
                Integer tempId = exp.getIdExpediente();
                if (exp.getIdExpediente() != null && exp.getIdExpediente() > 0) {
                    ExpedienteGeneral saved = expedienteService.actualizar(exp.getIdExpediente(), exp);
                    expedientesSincronizados.add(saved);
                    expedienteIdMap.put(tempId, saved.getIdExpediente());
                } else {
                    exp.setIdExpediente(null);
                    ExpedienteGeneral saved = expedienteService.guardar(exp);
                    expedientesSincronizados.add(saved);
                    if (tempId != null) {
                        expedienteIdMap.put(tempId, saved.getIdExpediente());
                    }
                }
            }
        }

        // 4. Sincronizar Documentos Ingresados
        if (request.getDocumentos() != null) {
            for (DocumentoIngresadoRequest docReq : request.getDocumentos()) {
                DocumentoIngresado doc = new DocumentoIngresado();
                doc.setNroDocumentoUnico(docReq.getNroDocumentoUnico());
                doc.setCantidadFolios(docReq.getCantidadFolios());
                doc.setFechaHoraRecepcion(docReq.getFechaHoraRecepcion());
                
                Integer realExpId = expedienteIdMap.getOrDefault(docReq.getIdExpediente(), docReq.getIdExpediente());
                Integer realAdmId = administradoIdMap.getOrDefault(docReq.getIdAdministrado(), docReq.getIdAdministrado());
                
                DocumentoIngresado saved = documentoService.guardar(doc, realExpId, docReq.getIdTipoDocumento(), realAdmId);
                documentosSincronizados.add(saved);
                if (docReq.getIdDocumento() != null) {
                    documentoIdMap.put(docReq.getIdDocumento(), saved.getIdDocumento());
                }
            }
        }

        // 5. Sincronizar Hojas de Ruta (Derivaciones)
        if (request.getDerivaciones() != null) {
            for (HojaRutaDerivacionRequest derReq : request.getDerivaciones()) {
                HojaRutaDerivacion der = new HojaRutaDerivacion();
                der.setCodigoBarrasSeguimiento(derReq.getCodigoBarrasSeguimiento());
                der.setFechaHoraDespacho(derReq.getFechaHoraDespacho());
                der.setPrioridadEnvio(derReq.getPrioridadEnvio());
                der.setFechaHoraRecepcion(derReq.getFechaHoraRecepcion());
                der.setObservacionesReceptor(derReq.getObservacionesReceptor());
                der.setEstadoDerivacion(derReq.getEstadoDerivacion());
                
                Integer realDocId = documentoIdMap.getOrDefault(derReq.getIdDocumento(), derReq.getIdDocumento());
                
                HojaRutaDerivacion saved = derivacionService.guardar(der, realDocId, derReq.getIdEmpleadoAsignado(), derReq.getIdOficinaProcedencia());
                derivacionesSincronizadas.add(saved);
                if (derReq.getIdDerivacion() != null) {
                    derivacionIdMap.put(derReq.getIdDerivacion(), saved.getIdDerivacion());
                }
            }
        }

        // 6. Sincronizar Actas de Archivamiento
        if (request.getActas() != null) {
            for (ActaArchivamientoRequest actaReq : request.getActas()) {
                ActaArchivamiento acta = new ActaArchivamiento();
                acta.setNroActaUnico(actaReq.getNroActaUnico());
                acta.setFechaHoraGuardado(actaReq.getFechaHoraGuardado());
                acta.setCostoDigitalizacion(actaReq.getCostoDigitalizacion());
                acta.setCostoArancelCustodia(actaReq.getCostoArancelCustodia());
                acta.setCostoFinalProcesamiento(actaReq.getCostoFinalProcesamiento());
                
                Integer realDerivId = derivacionIdMap.getOrDefault(actaReq.getIdDerivacion(), actaReq.getIdDerivacion());
                
                actasSincronizadas.add(actaService.guardar(acta, realDerivId, actaReq.getIdUbicacionArchivo()));
            }
        }

        return new SyncPushResponse("SUCCESS", administradosSincronizados, direccionesSincronizadas,
                expedientesSincronizados, documentosSincronizados, derivacionesSincronizadas, actasSincronizadas);
    }
}
