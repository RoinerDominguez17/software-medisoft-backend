package com.medisoftbackend.ubicacion.departamentos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {

    // Busca por el ID interno del país
    List<Departamento> findByPaisIdOrderByNombreAsc(Long idPais);

    // Busca por el código del país
    List<Departamento> findBYPaisCodigoOrderByNombreAsc(String codigoPais);
}
