package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.AdministradoDireccionRequest;
import pe.edu.unjfsc.smartgovbackend.entity.AdministradoDireccion;
import pe.edu.unjfsc.smartgovbackend.service.AdministradoDireccionService;

import java.util.List;

@RestController
@RequestMapping("/api/direcciones")
@CrossOrigin(origins = "*")
public class AdministradoDireccionController {

    private final AdministradoDireccionService direccionService;

    @Autowired
    public AdministradoDireccionController(AdministradoDireccionService direccionService) {
        this.direccionService = direccionService;
    }

    @GetMapping
    public ResponseEntity<List<AdministradoDireccion>> obtenerTodas() {
        return ResponseEntity.ok(direccionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdministradoDireccion> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(direccionService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<AdministradoDireccion> crear(@Valid @RequestBody AdministradoDireccionRequest request) {
        AdministradoDireccion direccion = new AdministradoDireccion();
        direccion.setTipoInmueble(request.getTipoInmueble());
        direccion.setCalle(request.getCalle());
        direccion.setNumero(request.getNumero());
        direccion.setComunaDistrito(request.getComunaDistrito());
        direccion.setCiudad(request.getCiudad());

        AdministradoDireccion guardada = direccionService.guardar(direccion, request.getIdAdministrado());
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdministradoDireccion> actualizar(@PathVariable Integer id, @Valid @RequestBody AdministradoDireccionRequest request) {
        AdministradoDireccion direccion = new AdministradoDireccion();
        direccion.setTipoInmueble(request.getTipoInmueble());
        direccion.setCalle(request.getCalle());
        direccion.setNumero(request.getNumero());
        direccion.setComunaDistrito(request.getComunaDistrito());
        direccion.setCiudad(request.getCiudad());

        AdministradoDireccion actualizada = direccionService.actualizar(id, direccion, request.getIdAdministrado());
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        direccionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

