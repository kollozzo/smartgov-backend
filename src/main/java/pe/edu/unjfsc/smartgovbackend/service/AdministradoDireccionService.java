package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.Administrado;
import pe.edu.unjfsc.smartgovbackend.entity.AdministradoDireccion;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.AdministradoDireccionRepository;
import pe.edu.unjfsc.smartgovbackend.repository.AdministradoRepository;

import java.util.List;

@Service
public class AdministradoDireccionService {

    private final AdministradoDireccionRepository direccionRepository;
    private final AdministradoRepository administradoRepository;

    @Autowired
    public AdministradoDireccionService(AdministradoDireccionRepository direccionRepository, AdministradoRepository administradoRepository) {
        this.direccionRepository = direccionRepository;
        this.administradoRepository = administradoRepository;
    }

    @Transactional(readOnly = true)
    public List<AdministradoDireccion> obtenerTodas() {
        return direccionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public AdministradoDireccion obtenerPorId(Integer id) {
        return direccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dirección de Administrado", "id", id));
    }

    @Transactional
    public AdministradoDireccion guardar(AdministradoDireccion direccion, Integer idAdministrado) {
        Administrado administrado = administradoRepository.findById(idAdministrado)
                .orElseThrow(() -> new ResourceNotFoundException("Administrado", "id", idAdministrado));
        direccion.setAdministrado(administrado);
        return direccionRepository.save(direccion);
    }

    @Transactional
    public AdministradoDireccion actualizar(Integer id, AdministradoDireccion detallesDireccion, Integer idAdministrado) {
        AdministradoDireccion direccion = obtenerPorId(id);
        Administrado administrado = administradoRepository.findById(idAdministrado)
                .orElseThrow(() -> new ResourceNotFoundException("Administrado", "id", idAdministrado));
        
        direccion.setAdministrado(administrado);
        direccion.setTipoInmueble(detallesDireccion.getTipoInmueble());
        direccion.setCalle(detallesDireccion.getCalle());
        direccion.setNumero(detallesDireccion.getNumero());
        direccion.setComunaDistrito(detallesDireccion.getComunaDistrito());
        direccion.setCiudad(detallesDireccion.getCiudad());
        
        return direccionRepository.save(direccion);
    }

    @Transactional
    public void eliminar(Integer id) {
        AdministradoDireccion direccion = obtenerPorId(id);
        direccionRepository.delete(direccion);
    }
}

