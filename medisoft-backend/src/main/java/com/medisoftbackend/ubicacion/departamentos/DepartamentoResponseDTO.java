package com.medisoftbackend.ubicacion.departamentos;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class DepartamentoResponseDTO {

    private final Long id;
    private final String codigo;
    private final String nombre;
}
