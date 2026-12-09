package com.medisoftbackend.ubicacion.municipios;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MunicipioService {

    private final MunicipioRepository municipioRepository;

    @Transactional(readOnly = true)
    public List<MunicipioResponseDTO> consultaPorId (Long idDepartamento){
        return municipioRepository.findByDepartamentoIdOrderByNombreAsc(idDepartamento).
                stream().
                map(this:: convertirADTO).
                toList();
    }

    public MunicipioResponseDTO convertirADTO(Municipio municipio){
        return new MunicipioResponseDTO(
                municipio.getId(),
                municipio.getNombre()
        );
    }
}
