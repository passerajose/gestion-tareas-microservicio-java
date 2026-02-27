package com.josepassera.microservicio_gestion_tareas.dto;

import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data // Incluye @Getter, @Setter, @ToString, @EqualsAndHashCode
@AllArgsConstructor // Genera un constructor con todos los campos
@NoArgsConstructor // Genera un constructor sin argumentos
public class TareaDto  {
    private long id;
    private String title;
    private String description;
    private boolean completed; // Boolean permite que sea null, boolean no. Para Boolean es .getCompleted, para boolean es .isCompleted
    private LocalDateTime createdAt;
    private UsuarioEntity usuario;
}
