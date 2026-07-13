package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.entity.TipoDocumento;
import pe.edu.unjfsc.smartgovbackend.service.TipoDocumentoService;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-documentos")
@CrossOrigin(origins = "*")
public class TipoDocumentoController {

    private final TipoDocumentoService tipoDocumentoService;

    @Autowired
    public TipoDocumentoController(TipoDocumentoService tipoDocumentoService) {
        this.tipoDocumentoService = tipoDocumentoService;
    }

    @GetMapping
    public ResponseEntity<List<TipoDocumento>> obtenerTodos() {
        return ResponseEntity.ok(tipoDocumentoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoDocumento> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(tipoDocumentoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<TipoDocumento> crear(@Valid @RequestBody TipoDocumento tipoDocumento) {
        return new ResponseEntity<>(tipoDocumentoService.guardar(tipoDocumento), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoDocumento> actualizar(@PathVariable Integer id, @Valid @RequestBody TipoDocumento tipoDocumento) {
        return ResponseEntity.ok(tipoDocumentoService.actualizar(id, tipoDocumento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        tipoDocumentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

