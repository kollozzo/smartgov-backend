package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.Oficina;
import pe.edu.unjfsc.smartgovbackend.entity.PersonalEspecialista;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.OficinaRepository;
import pe.edu.unjfsc.smartgovbackend.repository.PersonalEspecialistaRepository;

import java.util.List;

@Service
public class PersonalEspecialistaService {

    private final PersonalEspecialistaRepository personalRepository;
    private final OficinaRepository oficinaRepository;

    @Autowired
    public PersonalEspecialistaService(PersonalEspecialistaRepository personalRepository, OficinaRepository oficinaRepository) {
        this.personalRepository = personalRepository;
        this.oficinaRepository = oficinaRepository;
    }

    @Transactional(readOnly = true)
    public List<PersonalEspecialista> obtenerTodos() {
        return personalRepository.findAll();
    }

    @Transactional(readOnly = true)
    public PersonalEspecialista obtenerPorId(Integer id) {
        return personalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personal Especialista", "id", id));
    }

    @Transactional
    public PersonalEspecialista guardar(PersonalEspecialista personal, Integer idOficina) {
        Oficina oficina = oficinaRepository.findById(idOficina)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina", "id", idOficina));
        personal.setOficina(oficina);
        return personalRepository.save(personal);
    }

    @Transactional
    public PersonalEspecialista actualizar(Integer id, PersonalEspecialista detallesPersonal, Integer idOficina) {
        PersonalEspecialista personal = obtenerPorId(id);
        Oficina oficina = oficinaRepository.findById(idOficina)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina", "id", idOficina));
        
        personal.setCodigoEmpleado(detallesPersonal.getCodigoEmpleado());
        personal.setNombreCompleto(detallesPersonal.getNombreCompleto());
        personal.setCargo(detallesPersonal.getCargo());
        personal.setOficina(oficina);
        
        return personalRepository.save(personal);
    }

    @Transactional
    public void eliminar(Integer id) {
        PersonalEspecialista personal = obtenerPorId(id);
        personalRepository.delete(personal);
    }
}

