package com.medisoftbackend.ubicacion.paises;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaisService {

    private final PaisRepository paisRepository;

    @Transactional(readOnly = true)
    public List<PaisResponseDTO> listadoDePaises(){
        return paisRepository.findAllByOrderByNombreAsc().
                stream().
                map(this::convertirADTO).
                toList();
    }

    public PaisResponseDTO convertirADTO(Pais pais){
        return new PaisResponseDTO(
                pais.getId(),
                pais.getNombre()
        );
    }
}
