package com.ejercicio.gestionuniversidades.entities;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Student")
@Data
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String apellido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "career_id")
    private CareerEntity career;


}
