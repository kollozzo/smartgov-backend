package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.Oficina;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.OficinaRepository;

import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository oficinaRepository;

    @Autowired
    public OficinaService(OficinaRepository oficinaRepository) {
        this.oficinaRepository = oficinaRepository;
    }

    @Transactional(readOnly = true)
    public List<Oficina> obtenerTodas() {
        return oficinaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Oficina obtenerPorId(Integer id) {
        return oficinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina", "id", id));
    }

    @Transactional
    public Oficina guardar(Oficina oficina) {
        return oficinaRepository.save(oficina);
    }

    @Transactional
    public Oficina actualizar(Integer id, Oficina detallesOficina) {
        Oficina oficina = obtenerPorId(id);
        oficina.setCodigoOficina(detallesOficina.getCodigoOficina());
        oficina.setSiglasOficiales(detallesOficina.getSiglasOficiales());
        oficina.setNombreUnidad(detallesOficina.getNombreUnidad());
        return oficinaRepository.save(oficina);
    }

    @Transactional
    public void eliminar(Integer id) {
        Oficina oficina = obtenerPorId(id);
        oficinaRepository.delete(oficina);
    }
}

