package com.medisoftbackend.paciente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PacienteRequestDTO(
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
