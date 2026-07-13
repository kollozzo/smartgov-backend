package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.entity.Oficina;
import pe.edu.unjfsc.smartgovbackend.service.OficinaService;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@CrossOrigin(origins = "*")
public class OficinaController {

    private final OficinaService oficinaService;

    @Autowired
    public OficinaController(OficinaService oficinaService) {
        this.oficinaService = oficinaService;
    }

    @GetMapping
    public ResponseEntity<List<Oficina>> obtenerTodas() {
        return ResponseEntity.ok(oficinaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Oficina> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(oficinaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Oficina> crear(@Valid @RequestBody Oficina oficina) {
        return new ResponseEntity<>(oficinaService.guardar(oficina), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Oficina> actualizar(@PathVariable Integer id, @Valid @RequestBody Oficina oficina) {
        return ResponseEntity.ok(oficinaService.actualizar(id, oficina));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        oficinaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

