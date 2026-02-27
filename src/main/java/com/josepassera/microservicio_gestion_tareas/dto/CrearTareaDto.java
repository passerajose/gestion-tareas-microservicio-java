package com.josepassera.microservicio_gestion_tareas.dto;

import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearTareaDto(
    @NotBlank(message = "El título es obligatorio.")
    @Size(max = 100)
    String title,

    @NotBlank(message = "la descripción es obligatorio.")
    @Size(max = 255)
    String description
) {
}
