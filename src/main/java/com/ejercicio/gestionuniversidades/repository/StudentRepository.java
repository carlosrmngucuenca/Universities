package com.ejercicio.gestionuniversidades.repository;

import com.ejercicio.gestionuniversidades.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    List<StudentEntity> findByCareerId(Long id);
}
