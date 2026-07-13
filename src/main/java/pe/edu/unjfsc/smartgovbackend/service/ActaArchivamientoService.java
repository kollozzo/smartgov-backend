package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.ActaArchivamiento;
import pe.edu.unjfsc.smartgovbackend.entity.ArchivoFisicoCentral;
import pe.edu.unjfsc.smartgovbackend.entity.HojaRutaDerivacion;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.ActaArchivamientoRepository;
import pe.edu.unjfsc.smartgovbackend.repository.ArchivoFisicoCentralRepository;
import pe.edu.unjfsc.smartgovbackend.repository.HojaRutaDerivacionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActaArchivamientoService {

    private final ActaArchivamientoRepository actaRepository;
    private final HojaRutaDerivacionRepository derivacionRepository;
    private final ArchivoFisicoCentralRepository archivoRepository;

    @Autowired
    public ActaArchivamientoService(ActaArchivamientoRepository actaRepository,
                                   HojaRutaDerivacionRepository derivacionRepository,
                                   ArchivoFisicoCentralRepository archivoRepository) {
        this.actaRepository = actaRepository;
        this.derivacionRepository = derivacionRepository;
        this.archivoRepository = archivoRepository;
    }

    @Transactional(readOnly = true)
    public List<ActaArchivamiento> obtenerTodas() {
        return actaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ActaArchivamiento obtenerPorId(Integer id) {
        return actaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Acta de Archivamiento", "id", id));
    }

    @Transactional
    public ActaArchivamiento guardar(ActaArchivamiento acta, Integer idDerivacion, Integer idUbicacion) {
        HojaRutaDerivacion derivacion = derivacionRepository.findById(idDerivacion).orElse(null);
        if (derivacion == null) {
            derivacion = derivacionRepository.findAll().stream().findFirst().orElse(null);
        }
        
        ArchivoFisicoCentral ubicacion = archivoRepository.findById(idUbicacion).orElse(null);
        if (ubicacion == null) {
            ubicacion = archivoRepository.findAll().stream().findFirst().orElse(null);
        }

        acta.setDerivacion(derivacion);
        acta.setUbicacionArchivo(ubicacion);
        if (acta.getFechaHoraGuardado() == null) {
            acta.setFechaHoraGuardado(LocalDateTime.now());
        }

        return actaRepository.save(acta);
    }

    @Transactional
    public ActaArchivamiento actualizar(Integer id, ActaArchivamiento detallesActa, Integer idDerivacion, Integer idUbicacion) {
        ActaArchivamiento acta = obtenerPorId(id);
        HojaRutaDerivacion derivacion = derivacionRepository.findById(idDerivacion)
                .orElseThrow(() -> new ResourceNotFoundException("Derivación (Hoja de Ruta)", "id", idDerivacion));
        ArchivoFisicoCentral ubicacion = archivoRepository.findById(idUbicacion)
                .orElseThrow(() -> new ResourceNotFoundException("Ubicación Archivo Físico", "id", idUbicacion));

        acta.setNroActaUnico(detallesActa.getNroActaUnico());
        if (detallesActa.getFechaHoraGuardado() != null) {
            acta.setFechaHoraGuardado(detallesActa.getFechaHoraGuardado());
        }
        acta.setCostoDigitalizacion(detallesActa.getCostoDigitalizacion());
        acta.setCostoArancelCustodia(detallesActa.getCostoArancelCustodia());
        acta.setCostoFinalProcesamiento(detallesActa.getCostoFinalProcesamiento());
        
        acta.setDerivacion(derivacion);
        acta.setUbicacionArchivo(ubicacion);

        return actaRepository.save(acta);
    }

    @Transactional
    public void eliminar(Integer id) {
        ActaArchivamiento acta = obtenerPorId(id);
        actaRepository.delete(acta);
    }
}

