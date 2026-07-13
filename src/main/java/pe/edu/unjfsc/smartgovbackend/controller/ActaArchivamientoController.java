package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.ActaArchivamientoRequest;
import pe.edu.unjfsc.smartgovbackend.entity.ActaArchivamiento;
import pe.edu.unjfsc.smartgovbackend.service.ActaArchivamientoService;

import java.util.List;

@RestController
@RequestMapping("/api/actas")
@CrossOrigin(origins = "*")
public class ActaArchivamientoController {

    private final ActaArchivamientoService actaService;

    @Autowired
    public ActaArchivamientoController(ActaArchivamientoService actaService) {
        this.actaService = actaService;
    }

    @GetMapping
    public ResponseEntity<List<ActaArchivamiento>> obtenerTodas() {
        return ResponseEntity.ok(actaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActaArchivamiento> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(actaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ActaArchivamiento> crear(@Valid @RequestBody ActaArchivamientoRequest request) {
        ActaArchivamiento acta = new ActaArchivamiento();
        acta.setNroActaUnico(request.getNroActaUnico());
        acta.setFechaHoraGuardado(request.getFechaHoraGuardado());
        acta.setCostoDigitalizacion(request.getCostoDigitalizacion());
        acta.setCostoArancelCustodia(request.getCostoArancelCustodia());
        acta.setCostoFinalProcesamiento(request.getCostoFinalProcesamiento());

        ActaArchivamiento guardada = actaService.guardar(acta, request.getIdDerivacion(), request.getIdUbicacionArchivo());
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActaArchivamiento> actualizar(@PathVariable Integer id, @Valid @RequestBody ActaArchivamientoRequest request) {
        ActaArchivamiento acta = new ActaArchivamiento();
        acta.setNroActaUnico(request.getNroActaUnico());
        acta.setFechaHoraGuardado(request.getFechaHoraGuardado());
        acta.setCostoDigitalizacion(request.getCostoDigitalizacion());
        acta.setCostoArancelCustodia(request.getCostoArancelCustodia());
        acta.setCostoFinalProcesamiento(request.getCostoFinalProcesamiento());

        ActaArchivamiento actualizada = actaService.actualizar(id, acta, request.getIdDerivacion(), request.getIdUbicacionArchivo());
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        actaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

