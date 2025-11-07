package com.ejercicio.gestionuniversidades.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CareerRequestDTO {

    private String nombre;
    private Long universityId;
}
