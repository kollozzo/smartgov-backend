package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.DocumentoIngresado;
import pe.edu.unjfsc.smartgovbackend.entity.HojaRutaDerivacion;
import pe.edu.unjfsc.smartgovbackend.entity.Oficina;
import pe.edu.unjfsc.smartgovbackend.entity.PersonalEspecialista;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.DocumentoIngresadoRepository;
import pe.edu.unjfsc.smartgovbackend.repository.HojaRutaDerivacionRepository;
import pe.edu.unjfsc.smartgovbackend.repository.OficinaRepository;
import pe.edu.unjfsc.smartgovbackend.repository.PersonalEspecialistaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HojaRutaDerivacionService {

    private final HojaRutaDerivacionRepository derivacionRepository;
    private final DocumentoIngresadoRepository documentoRepository;
    private final PersonalEspecialistaRepository personalRepository;
    private final OficinaRepository oficinaRepository;

    @Autowired
    public HojaRutaDerivacionService(HojaRutaDerivacionRepository derivacionRepository,
                                      DocumentoIngresadoRepository documentoRepository,
                                      PersonalEspecialistaRepository personalRepository,
                                      OficinaRepository oficinaRepository) {
        this.derivacionRepository = derivacionRepository;
        this.documentoRepository = documentoRepository;
        this.personalRepository = personalRepository;
        this.oficinaRepository = oficinaRepository;
    }

    @Transactional(readOnly = true)
    public List<HojaRutaDerivacion> obtenerTodas() {
        return derivacionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public HojaRutaDerivacion obtenerPorId(Integer id) {
        return derivacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Derivación (Hoja de Ruta)", "id", id));
    }

    @Transactional
    public HojaRutaDerivacion guardar(HojaRutaDerivacion derivacion, Integer idDoc, Integer idEmp, Integer idOficina) {
        DocumentoIngresado doc = documentoRepository.findById(idDoc).orElse(null);
        if (doc == null) {
            doc = documentoRepository.findAll().stream().findFirst().orElse(null);
        }
        
        PersonalEspecialista emp = personalRepository.findById(idEmp).orElse(null);
        if (emp == null) {
            emp = personalRepository.findAll().stream().findFirst().orElse(null);
        }
        
        Oficina oficina = oficinaRepository.findById(idOficina).orElse(null);
        if (oficina == null) {
            oficina = oficinaRepository.findAll().stream().findFirst().orElse(null);
        }

        derivacion.setDocumento(doc);
        derivacion.setEmpleadoAsignado(emp);
        derivacion.setOficinaProcedencia(oficina);
        if (derivacion.getFechaHoraDespacho() == null) {
            derivacion.setFechaHoraDespacho(LocalDateTime.now());
        }

        return derivacionRepository.save(derivacion);
    }

    @Transactional
    public HojaRutaDerivacion actualizar(Integer id, HojaRutaDerivacion detallesDerivacion, Integer idDoc, Integer idEmp, Integer idOficina) {
        HojaRutaDerivacion derivacion = obtenerPorId(id);
        DocumentoIngresado doc = documentoRepository.findById(idDoc)
                .orElseThrow(() -> new ResourceNotFoundException("Documento", "id", idDoc));
        PersonalEspecialista emp = personalRepository.findById(idEmp)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", "id", idEmp));
        Oficina oficina = oficinaRepository.findById(idOficina)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina", "id", idOficina));

        derivacion.setCodigoBarrasSeguimiento(detallesDerivacion.getCodigoBarrasSeguimiento());
        if (detallesDerivacion.getFechaHoraDespacho() != null) {
            derivacion.setFechaHoraDespacho(detallesDerivacion.getFechaHoraDespacho());
        }
        derivacion.setPrioridadEnvio(detallesDerivacion.getPrioridadEnvio());
        derivacion.setFechaHoraRecepcion(detallesDerivacion.getFechaHoraRecepcion());
        derivacion.setObservacionesReceptor(detallesDerivacion.getObservacionesReceptor());
        derivacion.setEstadoDerivacion(detallesDerivacion.getEstadoDerivacion());
        
        derivacion.setDocumento(doc);
        derivacion.setEmpleadoAsignado(emp);
        derivacion.setOficinaProcedencia(oficina);

        return derivacionRepository.save(derivacion);
    }

    @Transactional
    public void eliminar(Integer id) {
        HojaRutaDerivacion derivacion = obtenerPorId(id);
        derivacionRepository.delete(derivacion);
    }
}

