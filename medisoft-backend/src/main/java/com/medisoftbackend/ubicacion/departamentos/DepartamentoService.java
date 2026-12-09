package com.medisoftbackend.ubicacion.departamentos;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    @Transactional(readOnly = true)
    public List<DepartamentoResponseDTO> consultaPorPaisId(Long idPais){
        return departamentoRepository.findByPaisIdOrderByNombreAsc(idPais)
                .stream()
                .map(this::convertirADTO).
                toList();
    }

    private DepartamentoResponseDTO convertirADTO(Departamento departamento){
        return new DepartamentoResponseDTO(
                departamento.getId(),
                departamento.getNombre()
        );
    }

}
