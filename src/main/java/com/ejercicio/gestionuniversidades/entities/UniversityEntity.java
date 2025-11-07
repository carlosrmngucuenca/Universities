package com.ejercicio.gestionuniversidades.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "University")
@Data
public class UniversityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<CareerEntity> careers = new ArrayList<>();
}
