package pe.edu.unjfsc.smartgovbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.unjfsc.smartgovbackend.entity.ActaArchivamiento;

@Repository
public interface ActaArchivamientoRepository extends JpaRepository<ActaArchivamiento, Integer> {
}

