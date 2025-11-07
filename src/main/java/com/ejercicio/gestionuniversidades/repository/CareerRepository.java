package com.ejercicio.gestionuniversidades.repository;

import com.ejercicio.gestionuniversidades.entities.CareerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CareerRepository extends JpaRepository<CareerEntity,Long> {

    List<CareerEntity> findByUniversityId(Long id);

}
