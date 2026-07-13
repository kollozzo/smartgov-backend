package pe.edu.unjfsc.smartgovbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unjfsc.smartgovbackend.entity.TipoDocumento;
import pe.edu.unjfsc.smartgovbackend.exception.ResourceNotFoundException;
import pe.edu.unjfsc.smartgovbackend.repository.TipoDocumentoRepository;

import java.util.List;

@Service
public class TipoDocumentoService {

    private final TipoDocumentoRepository tipoDocumentoRepository;

    @Autowired
    public TipoDocumentoService(TipoDocumentoRepository tipoDocumentoRepository) {
        this.tipoDocumentoRepository = tipoDocumentoRepository;
    }

    @Transactional(readOnly = true)
    public List<TipoDocumento> obtenerTodos() {
        return tipoDocumentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public TipoDocumento obtenerPorId(Integer id) {
        return tipoDocumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de Documento", "id", id));
    }

    @Transactional
    public TipoDocumento guardar(TipoDocumento tipoDocumento) {
        return tipoDocumentoRepository.save(tipoDocumento);
    }

    @Transactional
    public TipoDocumento actualizar(Integer id, TipoDocumento detallesTipo) {
        TipoDocumento tipo = obtenerPorId(id);
        tipo.setNombreTipoDocumento(detallesTipo.getNombreTipoDocumento());
        return tipoDocumentoRepository.save(tipo);
    }

    @Transactional
    public void eliminar(Integer id) {
        TipoDocumento tipo = obtenerPorId(id);
        tipoDocumentoRepository.delete(tipo);
    }
}

