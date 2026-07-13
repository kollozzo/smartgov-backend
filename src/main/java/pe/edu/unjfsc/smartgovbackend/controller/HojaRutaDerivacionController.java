package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.HojaRutaDerivacionRequest;
import pe.edu.unjfsc.smartgovbackend.entity.HojaRutaDerivacion;
import pe.edu.unjfsc.smartgovbackend.service.HojaRutaDerivacionService;

import java.util.List;

@RestController
@RequestMapping("/api/derivaciones")
@CrossOrigin(origins = "*")
public class HojaRutaDerivacionController {

    private final HojaRutaDerivacionService derivacionService;

    @Autowired
    public HojaRutaDerivacionController(HojaRutaDerivacionService derivacionService) {
        this.derivacionService = derivacionService;
    }

    @GetMapping
    public ResponseEntity<List<HojaRutaDerivacion>> obtenerTodas() {
        return ResponseEntity.ok(derivacionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HojaRutaDerivacion> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(derivacionService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<HojaRutaDerivacion> crear(@Valid @RequestBody HojaRutaDerivacionRequest request) {
        HojaRutaDerivacion derivacion = new HojaRutaDerivacion();
        derivacion.setCodigoBarrasSeguimiento(request.getCodigoBarrasSeguimiento());
        derivacion.setFechaHoraDespacho(request.getFechaHoraDespacho());
        derivacion.setPrioridadEnvio(request.getPrioridadEnvio());
        derivacion.setFechaHoraRecepcion(request.getFechaHoraRecepcion());
        derivacion.setObservacionesReceptor(request.getObservacionesReceptor());
        derivacion.setEstadoDerivacion(request.getEstadoDerivacion());

        HojaRutaDerivacion guardada = derivacionService.guardar(derivacion, request.getIdDocumento(), request.getIdEmpleadoAsignado(), request.getIdOficinaProcedencia());
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HojaRutaDerivacion> actualizar(@PathVariable Integer id, @Valid @RequestBody HojaRutaDerivacionRequest request) {
        HojaRutaDerivacion derivacion = new HojaRutaDerivacion();
        derivacion.setCodigoBarrasSeguimiento(request.getCodigoBarrasSeguimiento());
        derivacion.setFechaHoraDespacho(request.getFechaHoraDespacho());
        derivacion.setPrioridadEnvio(request.getPrioridadEnvio());
        derivacion.setFechaHoraRecepcion(request.getFechaHoraRecepcion());
        derivacion.setObservacionesReceptor(request.getObservacionesReceptor());
        derivacion.setEstadoDerivacion(request.getEstadoDerivacion());

        HojaRutaDerivacion actualizada = derivacionService.actualizar(id, derivacion, request.getIdDocumento(), request.getIdEmpleadoAsignado(), request.getIdOficinaProcedencia());
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        derivacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

