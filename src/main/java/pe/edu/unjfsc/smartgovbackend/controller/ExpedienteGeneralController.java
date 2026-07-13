package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.entity.ExpedienteGeneral;
import pe.edu.unjfsc.smartgovbackend.service.ExpedienteGeneralService;

import java.util.List;

@RestController
@RequestMapping("/api/expedientes")
@CrossOrigin(origins = "*")
public class ExpedienteGeneralController {

    private final ExpedienteGeneralService expedienteService;

    @Autowired
    public ExpedienteGeneralController(ExpedienteGeneralService expedienteService) {
        this.expedienteService = expedienteService;
    }

    @GetMapping
    public ResponseEntity<List<ExpedienteGeneral>> obtenerTodos() {
        return ResponseEntity.ok(expedienteService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedienteGeneral> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(expedienteService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ExpedienteGeneral> crear(@Valid @RequestBody ExpedienteGeneral expediente) {
        return new ResponseEntity<>(expedienteService.guardar(expediente), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpedienteGeneral> actualizar(@PathVariable Integer id, @Valid @RequestBody ExpedienteGeneral expediente) {
        return ResponseEntity.ok(expedienteService.actualizar(id, expediente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        expedienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

