package com.ejercicio.gestionuniversidades.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CareerResponseDTO {
    private Long id;
    private String nombre;
    private ResponseUniversityDTO responseUniversityDTO;

}
