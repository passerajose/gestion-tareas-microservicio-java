package com.josepassera.microservicio_gestion_tareas.mapper;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TareaMapper {

    // toEntity (1)

    public TareaEntity toEntity(TareaDto tareaDto) {
        return new TareaEntity(tareaDto.getTitle(), tareaDto.getDescription(), tareaDto.isCompleted(), tareaDto.getUsuario());
    }

    // toDto (3)

    public void updateEntityFromDto(ActualizarTareaDto dto, TareaEntity tareaEntity) {
        tareaEntity.setTitle(dto.title());
        tareaEntity.setDescription(dto.description());
        tareaEntity.setCreatedAt(dto.createdAt());
    }

    public TareaDto toDto(TareaEntity tareaEntity) {
        return new TareaDto(tareaEntity.getId(), tareaEntity.getTitle(), tareaEntity.getDescription(), tareaEntity.isCompleted(), tareaEntity.getCreatedAt(), tareaEntity.getUsuario());
    }

    // Convertir una lista de TareasEntity en una lista de TareasDto
    public List<TareaDto> toDto (List<TareaEntity> tareas) {
        List<TareaDto> dtoList = new ArrayList<>();
        for (TareaEntity tarea : tareas) {
            dtoList.add(toDto(tarea));
        }
        return dtoList;
    }
}
