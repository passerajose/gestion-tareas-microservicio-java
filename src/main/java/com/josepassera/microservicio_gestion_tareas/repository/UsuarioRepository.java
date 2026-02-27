package com.josepassera.microservicio_gestion_tareas.repository;

import com.josepassera.microservicio_gestion_tareas.dto.UsuarioTareasCountDTO;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    // ya se incluyen operaciones CRUD básicas

    // Retorna el número total de tareas por usuario
    @Query("""
       SELECT new com.josepassera.microservicio_gestion_tareas.dto.UsuarioTareasCountDTO(u.nombre, COUNT(t))
       FROM UsuarioEntity u
       JOIN u.tareas t
       GROUP BY u.nombre
       """)
    List<UsuarioTareasCountDTO> countTareasByUsuario();
}
