package com.josepassera.microservicio_gestion_tareas.dto;

import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record UsuarioDto(
        @NotNull Long id,
        @NotBlank @Size(max = 150) String nombre,
        Boolean activo,
        List<TareaEntity> tareas
) {
}
