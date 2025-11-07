package com.ejercicio.gestionuniversidades.controller;

import com.ejercicio.gestionuniversidades.dtos.CareerResponseDTO;
import com.ejercicio.gestionuniversidades.dtos.RequestUniversityDTO;
import com.ejercicio.gestionuniversidades.dtos.ResponseUniversityDTO;
import com.ejercicio.gestionuniversidades.service.UniversityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/universities")
public class UniversityController {

    UniversityService universityService;


    @GetMapping
    public List<ResponseUniversityDTO> getAllUniversity() {
        return universityService.obtenerTodasLasUniversidades();

    }


    @PostMapping
    public ResponseEntity<ResponseUniversityDTO> createUniversity(@Validated @RequestBody RequestUniversityDTO requestUniversityDTO) {
        ResponseUniversityDTO responseUniversityDTO = universityService.createUniversity(requestUniversityDTO);
        return new ResponseEntity<>(responseUniversityDTO, HttpStatus.OK);


    }


    @GetMapping("/{id}")
    public List<CareerResponseDTO> obtenerCarrerasPorUniversidad(@PathVariable Long id) {
        return universityService.obtenerCarrerasPorUniversidad(id);
    }







}
