package com.medisoftbackend.pacientes.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PacienteCreateDTO(
        @NotBlank(message = "Diligenciar campo obligatorio")
        @Size(max = 50)
        String numeroDocumento,

        @NotBlank(message = "Diligenciar campo obligatorio")
        @Size(max = 50)
        String primerNombre,

        @Size(max = 50)
        String segundoNombre,

        @NotBlank(message = "Diligenciar campo obligatorio")
        @Size(max = 50)
        String primerApellido,

        @Size(max = 50)
        String segundoApellido,

        @NotNull(message = "Debe seleccionar una opcion")
        String sexo,

        @NotNull(message = "Diligenciar campo obligatorio")
        @Past(message = "Debe ingresar fecha de nacimiento valida")
        LocalDate fechaNacimiento,

        @NotNull(message = "Debe seleccionar una opción")
        Long idMunicipio,

        @NotBlank(message = "Diligenciar campo obligatorio")
        @Email(message = "Ingrese una dirección de correo valida")
        @Size(max = 150)
        String email,

        @NotBlank(message = "Diligenciar campo obligatorio")
        @Size(max = 150)
        String direccion,

        @Size(max = 50)
        String telefono,

        @NotBlank(message = "Diligenciar campo obligatorio")
        @Size(max = 50)
        String celular,

        @NotNull(message = "Debe seleccionar una opción")
        String eps,

        @NotNull(message = "Debe seleccionar una opción")
        String regimen
) {
}
