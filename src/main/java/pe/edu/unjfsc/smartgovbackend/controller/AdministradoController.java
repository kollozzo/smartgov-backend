package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.entity.Administrado;
import pe.edu.unjfsc.smartgovbackend.service.AdministradoService;

import java.util.List;

@RestController
@RequestMapping("/api/administrados")
@CrossOrigin(origins = "*")
public class AdministradoController {

    private final AdministradoService administradoService;

    @Autowired
    public AdministradoController(AdministradoService administradoService) {
        this.administradoService = administradoService;
    }

    @GetMapping
    public ResponseEntity<List<Administrado>> obtenerTodos() {
        return ResponseEntity.ok(administradoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrado> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(administradoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Administrado> crear(@Valid @RequestBody Administrado administrado) {
        return new ResponseEntity<>(administradoService.guardar(administrado), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrado> actualizar(@PathVariable Integer id, @Valid @RequestBody Administrado administrado) {
        return ResponseEntity.ok(administradoService.actualizar(id, administrado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        administradoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

