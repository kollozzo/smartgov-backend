package pe.edu.unjfsc.smartgovbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.unjfsc.smartgovbackend.entity.DocumentoIngresado;

@Repository
public interface DocumentoIngresadoRepository extends JpaRepository<DocumentoIngresado, Integer> {
}

