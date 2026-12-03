package com.medisoftbackend.ubicacion.pais;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long>{

    List<Pais> findAllByOrderByNombreAsc();

    // Para buscar coincidencias parciales
    List<Pais> findByNombreContainingIgnoreCaseOrderByNombreAcs(String nombre);

    // Por si necesitas buscar un país exacto
    Optional<Pais> findByNombreIgnoreCase(String nombre);

}