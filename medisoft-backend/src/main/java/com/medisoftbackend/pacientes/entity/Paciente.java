package com.medisoftbackend.pacientes.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.medisoftbackend.ubicacion.paises.Pais;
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
    @Column(name = "fecha_nacimiento",nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "fecha_registro",nullable = false, updatable = false)
    private LocalDate fechaRegistro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nacionalidad_id", nullable = false)
    private Pais nacionalidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "municipio_id", nullable = false)
    private String municipioResidencia;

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
    @Column(name = "eps_aseguradora",nullable = false ,length = 50)
    private String eps;

    @Column(name = "regimen_eps",nullable = false,length = 50)
    private String regimen;

    @Column(nullable = false,length = 15)
    private Boolean estado = true;
}
