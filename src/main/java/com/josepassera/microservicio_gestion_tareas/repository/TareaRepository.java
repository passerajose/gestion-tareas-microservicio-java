package com.josepassera.microservicio_gestion_tareas.repository;

import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<TareaEntity, Long> {
    // Ya se incluyen las funciones CRUD
}
