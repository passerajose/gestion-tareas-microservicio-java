package com.josepassera.microservicio_gestion_tareas.mapper;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import org.springframework.stereotype.Component;

@Component
public class TareaMapper {

    public TareaDto toDto(TareaEntity tareaEntity) {
        return new TareaDto(tareaEntity.getId(), tareaEntity.getTitle(), tareaEntity.getDescription(), tareaEntity.isCompleted(), tareaEntity.getCreatedAt());
    }

    public TareaEntity toEntity(TareaDto tareaDto) {
        return new TareaEntity(tareaDto.getTitle(), tareaDto.getDescription(), tareaDto.isCompleted());
    }

    public void updateEntityFromDto(ActualizarTareaDto dto, TareaEntity tareaEntity) {
        tareaEntity.setTitle(dto.title());
        tareaEntity.setDescription(dto.description());
        tareaEntity.setCreatedAt(dto.createdAt());
    }
}
