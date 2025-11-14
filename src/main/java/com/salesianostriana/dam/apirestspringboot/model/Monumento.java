package com.salesianostriana.dam.apirestspringboot.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name = "monumentos")
public class Monumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoPais;
    private String nombrePais;
    private String ciudad;
    private Double latitud;
    private Double longitud;
    private String nombre;
    private String descripcion;
    private String urlFoto;
}