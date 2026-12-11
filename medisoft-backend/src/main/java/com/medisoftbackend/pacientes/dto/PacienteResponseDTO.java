package com.medisoftbackend.pacientes.dto;

public record PacienteResponseDTO(
        String numeroDocumento,
        String primerNombre,
        String segundoNombre,
        String primerApellido,
        String segundoApellido,
        String sexo,
        String fechaNacimiento,
        Long municipio,
        String email,
        String direccion,
        String telefono,
        String celular,
        String eps,
        String regimen
) {
}
