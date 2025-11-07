package com.ejercicio.gestionuniversidades.service;

import com.ejercicio.gestionuniversidades.dtos.CareerResponseDTO;
import com.ejercicio.gestionuniversidades.dtos.RequestUniversityDTO;
import com.ejercicio.gestionuniversidades.dtos.ResponseUniversityDTO;
import com.ejercicio.gestionuniversidades.entities.CareerEntity;
import com.ejercicio.gestionuniversidades.entities.UniversityEntity;
import com.ejercicio.gestionuniversidades.repository.CareerRepository;
import com.ejercicio.gestionuniversidades.repository.UniversityRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UniversityService {

    private UniversityRepository universityRepository;
    private CareerRepository careerRepository;



    private ResponseUniversityDTO convertirA_DTO(UniversityEntity universityEntity) {
        ResponseUniversityDTO responseUniversityDTO = new ResponseUniversityDTO();
        responseUniversityDTO.setId(universityEntity.getId());
        responseUniversityDTO.setNombre(universityEntity.getNombre());
        return responseUniversityDTO;
    }

    private UniversityEntity convertirA_entidad(RequestUniversityDTO requestUniversityDTO){
        UniversityEntity universityEntity = new UniversityEntity();
        universityEntity.setNombre(requestUniversityDTO.getNombre());
        return universityEntity;
    }

    public List<ResponseUniversityDTO> obtenerTodasLasUniversidades(){
        List<UniversityEntity>  universityEntities = universityRepository.findAll();
        return universityEntities.stream().map(this::convertirA_DTO).collect(Collectors.toList());
    }

    public ResponseUniversityDTO createUniversity(RequestUniversityDTO requestUniversityDTO) {
        UniversityEntity universityEntity = convertirA_entidad(requestUniversityDTO);
        UniversityEntity universityEntitysaved =  universityRepository.save(universityEntity);
        return  convertirA_DTO(universityEntitysaved);

    }

    public List<CareerResponseDTO> obtenerCarrerasPorUniversidad(Long id){
        UniversityEntity universityEntity = universityRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Universidad no encontrada con el id: " + id));
        List<CareerEntity> careerEntityList = universityEntity.getCareers();
        return careerEntityList.stream().map((careerEntity)-> {
            CareerResponseDTO careerResponseDTO = new CareerResponseDTO();
            careerResponseDTO.setId(careerEntity.getId());
            careerResponseDTO.setNombre(careerEntity.getNombre());
            return careerResponseDTO;
        }).collect(Collectors.toList());
    }
}
