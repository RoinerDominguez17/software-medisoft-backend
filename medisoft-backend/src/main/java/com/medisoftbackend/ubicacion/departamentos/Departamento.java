package com.medisoftbackend.ubicacion.departamentos;

import com.medisoftbackend.ubicacion.pais.Pais;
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
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_departamento", unique = true, nullable = false, length = 5)
    private String codigo;

    @Column(name = "nombre_departamento", nullable = false, unique = true, length = 50)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pais_id", unique = true, nullable = false)
    private Pais pais;
}