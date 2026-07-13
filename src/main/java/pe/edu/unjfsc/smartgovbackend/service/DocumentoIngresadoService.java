package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.Administrado;
import pe.edu.unjfsc.smartgovbackend.entity.DocumentoIngresado;
import pe.edu.unjfsc.smartgovbackend.entity.ExpedienteGeneral;
import pe.edu.unjfsc.smartgovbackend.entity.TipoDocumento;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.AdministradoRepository;
import pe.edu.unjfsc.smartgovbackend.repository.DocumentoIngresadoRepository;
import pe.edu.unjfsc.smartgovbackend.repository.ExpedienteGeneralRepository;
import pe.edu.unjfsc.smartgovbackend.repository.TipoDocumentoRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentoIngresadoService {

    private final DocumentoIngresadoRepository documentoRepository;
    private final ExpedienteGeneralRepository expedienteRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final AdministradoRepository administradoRepository;

    @Autowired
    public DocumentoIngresadoService(DocumentoIngresadoRepository documentoRepository,
                                      ExpedienteGeneralRepository expedienteRepository,
                                      TipoDocumentoRepository tipoDocumentoRepository,
                                      AdministradoRepository administradoRepository) {
        this.documentoRepository = documentoRepository;
        this.expedienteRepository = expedienteRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
        this.administradoRepository = administradoRepository;
    }

    @Transactional(readOnly = true)
    public List<DocumentoIngresado> obtenerTodos() {
        return documentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public DocumentoIngresado obtenerPorId(Integer id) {
        return documentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Documento Ingresado", "id", id));
    }

    @Transactional
    public DocumentoIngresado guardar(DocumentoIngresado documento, Integer idExpediente, Integer idTipoDoc, Integer idAdministrado) {
        ExpedienteGeneral expediente = expedienteRepository.findById(idExpediente).orElse(null);
        if (expediente == null) {
            expediente = expedienteRepository.findAll().stream().findFirst().orElse(null);
        }
        
        TipoDocumento tipoDoc = tipoDocumentoRepository.findById(idTipoDoc).orElse(null);
        if (tipoDoc == null) {
            tipoDoc = tipoDocumentoRepository.findAll().stream().findFirst().orElse(null);
        }
        
        Administrado administrado = administradoRepository.findById(idAdministrado).orElse(null);
        if (administrado == null) {
            administrado = administradoRepository.findAll().stream().findFirst().orElse(null);
        }

        documento.setExpediente(expediente);
        documento.setTipoDocumento(tipoDoc);
        documento.setAdministrado(administrado);
        if (documento.getFechaHoraRecepcion() == null) {
            documento.setFechaHoraRecepcion(LocalDateTime.now());
        }

        return documentoRepository.save(documento);
    }

    @Transactional
    public DocumentoIngresado actualizar(Integer id, DocumentoIngresado detallesDocumento, Integer idExpediente, Integer idTipoDoc, Integer idAdministrado) {
        DocumentoIngresado documento = obtenerPorId(id);
        ExpedienteGeneral expediente = expedienteRepository.findById(idExpediente)
                .orElseThrow(() -> new ResourceNotFoundException("Expediente General", "id", idExpediente));
        TipoDocumento tipoDoc = tipoDocumentoRepository.findById(idTipoDoc)
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de Documento", "id", idTipoDoc));
        Administrado administrado = administradoRepository.findById(idAdministrado)
                .orElseThrow(() -> new ResourceNotFoundException("Administrado", "id", idAdministrado));

        documento.setNroDocumentoUnico(detallesDocumento.getNroDocumentoUnico());
        documento.setCantidadFolios(detallesDocumento.getCantidadFolios());
        if (detallesDocumento.getFechaHoraRecepcion() != null) {
            documento.setFechaHoraRecepcion(detallesDocumento.getFechaHoraRecepcion());
        }
        documento.setExpediente(expediente);
        documento.setTipoDocumento(tipoDoc);
        documento.setAdministrado(administrado);

        return documentoRepository.save(documento);
    }

    @Transactional
    public void eliminar(Integer id) {
        DocumentoIngresado documento = obtenerPorId(id);
        documentoRepository.delete(documento);
    }
}

