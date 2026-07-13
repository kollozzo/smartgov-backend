package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.entity.ArchivoFisicoCentral;
import pe.edu.unjfsc.smartgovbackend.service.ArchivoFisicoCentralService;

import java.util.List;

@RestController
@RequestMapping("/api/archivos-fisicos")
@CrossOrigin(origins = "*")
public class ArchivoFisicoCentralController {

    private final ArchivoFisicoCentralService archivoService;

    @Autowired
    public ArchivoFisicoCentralController(ArchivoFisicoCentralService archivoService) {
        this.archivoService = archivoService;
    }

    @GetMapping
    public ResponseEntity<List<ArchivoFisicoCentral>> obtenerTodas() {
        return ResponseEntity.ok(archivoService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArchivoFisicoCentral> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(archivoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ArchivoFisicoCentral> crear(@Valid @RequestBody ArchivoFisicoCentral archivo) {
        return new ResponseEntity<>(archivoService.guardar(archivo), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArchivoFisicoCentral> actualizar(@PathVariable Integer id, @Valid @RequestBody ArchivoFisicoCentral archivo) {
        return ResponseEntity.ok(archivoService.actualizar(id, archivo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        archivoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

