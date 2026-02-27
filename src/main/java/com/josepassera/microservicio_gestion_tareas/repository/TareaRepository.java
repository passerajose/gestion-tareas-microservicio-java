package com.josepassera.microservicio_gestion_tareas.repository;

import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<TareaEntity, Long> {
    // Ya se incluyen las funciones CRUD

    // Obtener todas las tareas de un usuario por su id
    // Spring Data JPA junto con Hibernate hacen el query a partir del nombre del método
    // Equivalente --> SELECT * FROM tareas WHERE usuario_id = ?
    List<TareaEntity> findByUsuarioId (Long usuarioId);
}
