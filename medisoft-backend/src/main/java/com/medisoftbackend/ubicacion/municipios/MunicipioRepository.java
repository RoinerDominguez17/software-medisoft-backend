package com.medisoftbackend.ubicacion.municipios;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MunicipioRepository extends JpaRepository<Municipio, Long> {

    // Permite buscar municipios por el código DANE del departamento
    List<Municipio> findByDepartamentoCodigoOrderByNombreAsc(String codigoDepartamento);
}
