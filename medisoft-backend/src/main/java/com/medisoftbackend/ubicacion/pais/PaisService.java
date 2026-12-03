package com.medisoftbackend.ubicacion.pais;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaisService {

    private final PaisRepository paisRepository;

    @Transactional(readOnly = true)
    public List<Pais> ListadoDePaises(){
        return paisRepository.findAllByOrderByNombreAsc();
    }

    @Transactional(readOnly = true)
    public List<Pais> ConsultarPorNombre(String nombrePais){
        return paisRepository.findByNombreContainingIgnoreCaseOrderByNombreAcs(nombrePais);
    }
}
