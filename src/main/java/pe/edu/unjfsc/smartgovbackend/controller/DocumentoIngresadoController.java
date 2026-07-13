package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.DocumentoIngresadoRequest;
import pe.edu.unjfsc.smartgovbackend.entity.DocumentoIngresado;
import pe.edu.unjfsc.smartgovbackend.service.DocumentoIngresadoService;

import java.util.List;

@RestController
@RequestMapping("/api/documentos")
@CrossOrigin(origins = "*")
public class DocumentoIngresadoController {

    private final DocumentoIngresadoService documentoService;

    @Autowired
    public DocumentoIngresadoController(DocumentoIngresadoService documentoService) {
        this.documentoService = documentoService;
    }

    @GetMapping
    public ResponseEntity<List<DocumentoIngresado>> obtenerTodos() {
        return ResponseEntity.ok(documentoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentoIngresado> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(documentoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<DocumentoIngresado> crear(@Valid @RequestBody DocumentoIngresadoRequest request) {
        DocumentoIngresado doc = new DocumentoIngresado();
        doc.setNroDocumentoUnico(request.getNroDocumentoUnico());
        doc.setCantidadFolios(request.getCantidadFolios());
        doc.setFechaHoraRecepcion(request.getFechaHoraRecepcion());

        DocumentoIngresado guardado = documentoService.guardar(doc, request.getIdExpediente(), request.getIdTipoDocumento(), request.getIdAdministrado());
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentoIngresado> actualizar(@PathVariable Integer id, @Valid @RequestBody DocumentoIngresadoRequest request) {
        DocumentoIngresado doc = new DocumentoIngresado();
        doc.setNroDocumentoUnico(request.getNroDocumentoUnico());
        doc.setCantidadFolios(request.getCantidadFolios());
        doc.setFechaHoraRecepcion(request.getFechaHoraRecepcion());

        DocumentoIngresado actualizado = documentoService.actualizar(id, doc, request.getIdExpediente(), request.getIdTipoDocumento(), request.getIdAdministrado());
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        documentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

