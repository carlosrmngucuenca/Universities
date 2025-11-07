package com.ejercicio.gestionuniversidades.repository;


import com.ejercicio.gestionuniversidades.entities.UniversityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UniversityRepository extends JpaRepository<UniversityEntity, Long> {
}
