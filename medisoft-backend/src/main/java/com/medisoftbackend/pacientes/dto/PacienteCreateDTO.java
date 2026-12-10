package com.medisoftbackend.pacientes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PacienteCreateDTO(
        @NotBlank(message = "Llenar campo obligatorio")
        @Size(max = 50)
        String numeroDocumento,

        @NotBlank(message = "Llenar campo obligatorio")
        @Size(max = 50)
        String primerNombre,

        @NotBlank(message = "Llenar campo obligatorio")
        @Size(max = 50)
        String segundoNombre,

        @NotBlank(message = "Llenar campo obligatorio")
        @Size(max = 50)
        String primerApellido,

        @NotBlank(message = "Llenar campo obligatorio")
        @Size(max = 50)
        String segundoApellido


) {
}
