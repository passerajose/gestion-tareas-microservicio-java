package com.josepassera.microservicio_gestion_tareas.dto;

import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ActualizarTareaDto(
        @NotBlank(message = "El título es obligatorio")
        @Size(max = 100)
        String title,

        @Size(max = 255)
        String description,

        @Past(message = "La fecha debe ser pasada")
        LocalDateTime createdAt

) {

}
