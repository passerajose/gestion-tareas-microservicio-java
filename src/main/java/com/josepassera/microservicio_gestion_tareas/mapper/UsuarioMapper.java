package com.josepassera.microservicio_gestion_tareas.mapper;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarUsuarioDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearUsuarioDto;
import com.josepassera.microservicio_gestion_tareas.dto.UsuarioDto;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UsuarioMapper {

    // toEntity (3)

    public UsuarioEntity toEntity(UsuarioDto dto) {
        UsuarioEntity usuario = new UsuarioEntity(dto.nombre(), dto.activo(), dto.tareas());
        return usuario;
    }

    public UsuarioEntity toEntity(CrearUsuarioDto dto) {
        UsuarioEntity usuario = new UsuarioEntity(dto.nombre(), dto.activo(), dto.tareas());
        return usuario;
    }

    public UsuarioEntity toEntity(ActualizarUsuarioDto dto) {
        UsuarioEntity usuario = new UsuarioEntity(dto.nombre(), dto.activo(), dto.tareas());
        return usuario;
    }

    // toDto (2)

    public UsuarioDto toDto(UsuarioEntity entity) {
        UsuarioDto dto = new UsuarioDto(entity.getId(), entity.getNombre(), entity.getActivo(), entity.getTareas());
        return dto;
    }

    public void updateEntityFromDto (Long id, ActualizarUsuarioDto dto, UsuarioEntity entity) {
        entity.setNombre(dto.nombre());
        entity.setActivo(dto.activo());
        entity.setTareas(dto.tareas());
    }

    public List<UsuarioDto> toDto(List<UsuarioEntity> usuarioEntityList) {
        List<UsuarioDto> usuarioDtoList = new ArrayList<>();
        for (UsuarioEntity usuario : usuarioEntityList) {
            usuarioDtoList.add(toDto(usuario));
        }
        return usuarioDtoList;
    }
}
