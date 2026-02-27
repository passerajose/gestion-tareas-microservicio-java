package com.josepassera.microservicio_gestion_tareas.dto;

import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CrearUsuarioDto(
        @NotBlank(message = "El nombre es obligatoriopAc.") @Size(max = 150) String nombre,
        Boolean activo,
        List<TareaEntity> tareas
) {
}
