package com.medisoftbackend.pacientes.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.medisoftbackend.ubicacion.municipios.Municipio;
import com.medisoftbackend.ubicacion.paises.Pais;
import jakarta.persistence.*;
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

    @Column(unique = true, nullable = false, length = 50)
    private String numeroDocumento;

    @Column(nullable = false, length = 50)
    private String primerNombre;

    @Column(length = 50)
    private String segundoNombre;

    @Column(nullable = false, length = 50)
    private String primerApellido;

    @Column(length = 50)
    private String segundoApellido;

    @Column(nullable = false, length = 15)
    private String sexo;

    @JsonFormat (pattern = "dd-MM-yyyy")
    @Column(name = "fecha_nacimiento",nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "fecha_registro",nullable = false, updatable = false)
    private LocalDate fechaRegistro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "municipio_id", nullable = false)
    private Municipio Municipio;

    @Column(nullable = false ,length = 100)
    private String email;

    @Column(nullable = false,length = 150)
    private String direccion;

    @Column(length = 15)
    private String telefono;

    @Column(nullable = false ,length = 15)
    private String celular;

    @Column(name = "eps_aseguradora",nullable = false ,length = 50)
    private String eps;

    @Column(name = "regimen_eps",nullable = false,length = 50)
    private String regimen;

    @Column(nullable = false,length = 15)
    private Boolean estado = true;
}
