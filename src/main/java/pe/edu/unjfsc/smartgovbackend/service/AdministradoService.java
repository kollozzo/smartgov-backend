package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.Administrado;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.AdministradoRepository;

import java.util.List;

@Service
public class AdministradoService {

    private final AdministradoRepository administradoRepository;

    @Autowired
    public AdministradoService(AdministradoRepository administradoRepository) {
        this.administradoRepository = administradoRepository;
    }

    @Transactional(readOnly = true)
    public List<Administrado> obtenerTodos() {
        return administradoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Administrado obtenerPorId(Integer id) {
        return administradoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Administrado", "id", id));
    }

    @Transactional
    public Administrado guardar(Administrado administrado) {
        return administradoRepository.save(administrado);
    }

    @Transactional
    public Administrado actualizar(Integer id, Administrado detallesAdministrado) {
        Administrado administrado = obtenerPorId(id);
        administrado.setCodigoAdministrado(detallesAdministrado.getCodigoAdministrado());
        administrado.setDniRuc(detallesAdministrado.getDniRuc());
        administrado.setNombreRazonSocial(detallesAdministrado.getNombreRazonSocial());
        administrado.setTelefono(detallesAdministrado.getTelefono());
        administrado.setCorreoNotificaciones(detallesAdministrado.getCorreoNotificaciones());
        return administradoRepository.save(administrado);
    }

    @Transactional
    public void eliminar(Integer id) {
        Administrado administrado = obtenerPorId(id);
        administradoRepository.delete(administrado);
    }
}

