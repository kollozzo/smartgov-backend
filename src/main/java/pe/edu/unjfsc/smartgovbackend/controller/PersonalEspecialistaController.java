package pe.edu.unjfsc.smartgovbackend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unjfsc.smartgovbackend.dto.PersonalEspecialistaRequest;
import pe.edu.unjfsc.smartgovbackend.entity.PersonalEspecialista;
import pe.edu.unjfsc.smartgovbackend.service.PersonalEspecialistaService;

import java.util.List;

@RestController
@RequestMapping("/api/personal")
@CrossOrigin(origins = "*")
public class PersonalEspecialistaController {

    private final PersonalEspecialistaService personalService;

    @Autowired
    public PersonalEspecialistaController(PersonalEspecialistaService personalService) {
        this.personalService = personalService;
    }

    @GetMapping
    public ResponseEntity<List<PersonalEspecialista>> obtenerTodos() {
        return ResponseEntity.ok(personalService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonalEspecialista> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(personalService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<PersonalEspecialista> crear(@Valid @RequestBody PersonalEspecialistaRequest request) {
        PersonalEspecialista personal = new PersonalEspecialista();
        personal.setCodigoEmpleado(request.getCodigoEmpleado());
        personal.setNombreCompleto(request.getNombreCompleto());
        personal.setCargo(request.getCargo());
        
        PersonalEspecialista guardado = personalService.guardar(personal, request.getIdOficina());
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonalEspecialista> actualizar(@PathVariable Integer id, @Valid @RequestBody PersonalEspecialistaRequest request) {
        PersonalEspecialista personal = new PersonalEspecialista();
        personal.setCodigoEmpleado(request.getCodigoEmpleado());
        personal.setNombreCompleto(request.getNombreCompleto());
        personal.setCargo(request.getCargo());
        
        PersonalEspecialista actualizado = personalService.actualizar(id, personal, request.getIdOficina());
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        personalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

