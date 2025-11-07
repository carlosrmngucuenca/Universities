package com.ejercicio.gestionuniversidades.service;

import com.ejercicio.gestionuniversidades.dtos.CareerRequestDTO;
import com.ejercicio.gestionuniversidades.dtos.CareerResponseDTO;
import com.ejercicio.gestionuniversidades.dtos.ResponseUniversityDTO;
import com.ejercicio.gestionuniversidades.dtos.StudentResponseDTO;
import com.ejercicio.gestionuniversidades.entities.CareerEntity;
import com.ejercicio.gestionuniversidades.entities.StudentEntity;
import com.ejercicio.gestionuniversidades.entities.UniversityEntity;
import com.ejercicio.gestionuniversidades.repository.CareerRepository;
import com.ejercicio.gestionuniversidades.repository.StudentRepository;
import com.ejercicio.gestionuniversidades.repository.UniversityRepository;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CarreraService {

    private CareerRepository careerRepository;
    private UniversityRepository universityRepository;
    private StudentRepository studentRepository;

    private CareerResponseDTO convertirA_DTO (CareerEntity careerEntity){
        CareerResponseDTO careerResponseDTO = new CareerResponseDTO();
        careerResponseDTO.setNombre(careerEntity.getNombre());
        careerResponseDTO.setId(careerEntity.getId());
        UniversityEntity universityEntity = careerEntity.getUniversity();
        ResponseUniversityDTO  responseUniversityDTO = new ResponseUniversityDTO();
        responseUniversityDTO.setNombre(universityEntity.getNombre());
        responseUniversityDTO.setId(universityEntity.getId());
        careerResponseDTO.setResponseUniversityDTO(responseUniversityDTO);
        return careerResponseDTO;

    };

    private CareerEntity convertirA_Entity(CareerRequestDTO careerRequestDTO){
        CareerEntity careerEntity = new CareerEntity();
        careerEntity.setNombre(careerRequestDTO.getNombre());
        Optional<UniversityEntity> universityEntity = universityRepository.findById(careerRequestDTO.getUniversityId());
        universityEntity.ifPresent(careerEntity::setUniversity);

        return careerEntity;
    }

    public CareerResponseDTO createCareer(CareerRequestDTO careerRequestDTO){
        CareerEntity careerEntity = convertirA_Entity(careerRequestDTO);
        CareerEntity careerEntitySaved = careerRepository.save(careerEntity);
        return convertirA_DTO(careerEntitySaved);
    }

    public List<StudentResponseDTO> obtenerEstudiantesPorCarreras(Long carreraId){
        List<StudentEntity> savedStudentList = studentRepository.findByCareerId(carreraId);
        return savedStudentList.stream().map((studentEntity)->{
            StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
            studentResponseDTO.setId(studentEntity.getId());
            studentResponseDTO.setNombre(studentEntity.getName());
            studentResponseDTO.setApellido(studentEntity.getApellido());
            return studentResponseDTO;
        }).collect(Collectors.toList());
    }

    public List<StudentResponseDTO> obtenerTodosLosEstudiantes(){
        List<StudentEntity> savedStudentList = studentRepository.findAll();
        return savedStudentList.stream().map((studentEntity -> {
            StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
            studentResponseDTO.setId(studentEntity.getId());
            studentResponseDTO.setNombre(studentEntity.getName());
            studentResponseDTO.setApellido(studentEntity.getApellido());
            return studentResponseDTO;
        })).collect(Collectors.toList());
    }


}
