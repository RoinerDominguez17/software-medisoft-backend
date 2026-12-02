package com.medisoftbackend.paciente;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pacientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "numero de documento es obligatorio")
    @Size(max = 50)
    @Column(unique = true, nullable = false, length = 50)
    private String numeroDocumento;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String primerNombre;

    @Size(max = 50)
    @Column(length = 50)
    private String segundoNombre;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String primerApellido;

    @Size(max = 50)
    @Column(length = 50)
    private String segundoApellido;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 15)
    @Column(nullable = false, length = 15)
    private String sexo;

    @NotNull(message = "Diligenciar campo obligatorio")
    @Past(message = "Debe ingresar fecha de nacimiento valida")
    @JsonFormat (pattern = "dd-MM-yyyy")
    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Email(message = "Ingrese un correo valido")
    @Size(max = 100)
    @Column(nullable = false ,length = 100)
    private String email;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 150)
    @Column(nullable = false,length = 150)
    private String direccion;

    @Size(max = 15)
    @Column(length = 15)
    private String telefono;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 15)
    @Column(nullable = false ,length = 15)
    private String celular;

    @NotBlank(message = "Diligenciar campo obligatorio")
    @Size(max = 50)
    @Column(nullable = false ,length = 50)
    private String eps;

    private Boolean estado = true;
}
