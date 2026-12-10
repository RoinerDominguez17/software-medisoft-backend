package com.medisoftbackend.pacientes.repository;

import com.medisoftbackend.pacientes.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Spring genera el SQL automáticamente a partir del nombre del método
    Optional<Paciente> findByNumeroDocumento(String numeroDocumento);

    // Útil para validar antes de registrar que no exista un documento repetido
    boolean existsByNumeroDocumento(String numeroDocumento);

}
