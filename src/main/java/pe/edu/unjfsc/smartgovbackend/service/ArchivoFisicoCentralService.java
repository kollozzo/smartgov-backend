package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.ArchivoFisicoCentral;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.ArchivoFisicoCentralRepository;

import java.util.List;

@Service
public class ArchivoFisicoCentralService {

    private final ArchivoFisicoCentralRepository archivoRepository;

    @Autowired
    public ArchivoFisicoCentralService(ArchivoFisicoCentralRepository archivoRepository) {
        this.archivoRepository = archivoRepository;
    }

    @Transactional(readOnly = true)
    public List<ArchivoFisicoCentral> obtenerTodas() {
        return archivoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ArchivoFisicoCentral obtenerPorId(Integer id) {
        return archivoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ubicación Archivo Físico", "id", id));
    }

    @Transactional
    public ArchivoFisicoCentral guardar(ArchivoFisicoCentral archivo) {
        return archivoRepository.save(archivo);
    }

    @Transactional
    public ArchivoFisicoCentral actualizar(Integer id, ArchivoFisicoCentral detallesArchivo) {
        ArchivoFisicoCentral archivo = obtenerPorId(id);
        archivo.setCodigoAlmacen(detallesArchivo.getCodigoAlmacen());
        archivo.setNroPabellon(detallesArchivo.getNroPabellon());
        archivo.setNroEstante(detallesArchivo.getNroEstante());
        archivo.setNroCajaFisica(detallesArchivo.getNroCajaFisica());
        return archivoRepository.save(archivo);
    }

    @Transactional
    public void eliminar(Integer id) {
        ArchivoFisicoCentral archivo = obtenerPorId(id);
        archivoRepository.delete(archivo);
    }
}

