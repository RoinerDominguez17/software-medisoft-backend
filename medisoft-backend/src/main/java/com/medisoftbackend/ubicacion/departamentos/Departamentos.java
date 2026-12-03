package com.medisoftbackend.ubicacion.departamentos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "departamentos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Departamentos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nombre_departamento", nullable = false, unique = true, length = 50)
    private String nombreDeDepartamentos;

    @Column(name = "codigo_iso", unique = true, nullable = false, length = 5)
    private String codidoIso;
}
