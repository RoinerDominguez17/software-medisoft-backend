package com.medisoftbackend.ubicacion.municipios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipioRepository extends JpaRepository<Municipio, Long> {

    // Permite buscar municipios por id del departamento
    List<Municipio> findByDepartamentoIdOrderByNombreAsc(Long idDepartamento);
}
