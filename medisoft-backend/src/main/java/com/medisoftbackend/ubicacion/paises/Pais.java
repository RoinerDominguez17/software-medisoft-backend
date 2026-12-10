package com.medisoftbackend.ubicacion.paises;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "paises")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "codigo_numerico", unique = true, length = 3)
    private String codigo;

    @Column(name = "nombre_pais",nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, unique = true, length = 50)
    private String nacionalidad;
}
