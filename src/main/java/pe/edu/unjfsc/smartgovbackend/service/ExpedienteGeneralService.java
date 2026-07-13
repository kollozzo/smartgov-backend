package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.ExpedienteGeneral;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.ExpedienteGeneralRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpedienteGeneralService {

    private final ExpedienteGeneralRepository expedienteRepository;

    @Autowired
    public ExpedienteGeneralService(ExpedienteGeneralRepository expedienteRepository) {
        this.expedienteRepository = expedienteRepository;
    }

    @Transactional(readOnly = true)
    public List<ExpedienteGeneral> obtenerTodos() {
        return expedienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ExpedienteGeneral obtenerPorId(Integer id) {
        return expedienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expediente General", "id", id));
    }

    @Transactional
    public ExpedienteGeneral guardar(ExpedienteGeneral expediente) {
        if (expediente.getFechaHoraApertura() == null) {
            expediente.setFechaHoraApertura(LocalDateTime.now());
        }
        return expedienteRepository.save(expediente);
    }

    @Transactional
    public ExpedienteGeneral actualizar(Integer id, ExpedienteGeneral detallesExpediente) {
        ExpedienteGeneral expediente = obtenerPorId(id);
        expediente.setNroExpedienteAnual(detallesExpediente.getNroExpedienteAnual());
        if (detallesExpediente.getFechaHoraApertura() != null) {
            expediente.setFechaHoraApertura(detallesExpediente.getFechaHoraApertura());
        }
        expediente.setAsuntoGeneral(detallesExpediente.getAsuntoGeneral());
        expediente.setEstadoGlobal(detallesExpediente.getEstadoGlobal());
        return expedienteRepository.save(expediente);
    }

    @Transactional
    public void eliminar(Integer id) {
        ExpedienteGeneral expediente = obtenerPorId(id);
        expedienteRepository.delete(expediente);
    }
}

