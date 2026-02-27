package com.josepassera.microservicio_gestion_tareas.service;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import com.josepassera.microservicio_gestion_tareas.exception.TareaNotFoundException;
import com.josepassera.microservicio_gestion_tareas.exception.UsuarioNotFoundException;
import com.josepassera.microservicio_gestion_tareas.mapper.TareaMapper;
import com.josepassera.microservicio_gestion_tareas.repository.TareaRepository;
import com.josepassera.microservicio_gestion_tareas.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository repo;
    @Autowired
    private TareaMapper mapper;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public TareaDto crearTareaService(Long user_id, CrearTareaDto dto) {
        UsuarioEntity usuario = usuarioRepository.findById(user_id).orElseThrow(() -> new UsuarioNotFoundException(user_id));
        TareaEntity tareaEntity = new TareaEntity(dto.title(), dto.description(), false, usuario);

        // Verificar si el usuario de la tarea existe
//        if (!usuarioRepository.existsById(user_id)) {
//            throw new RuntimeException("El usuario con id "+user_id+" señalado en la tarea no existe");
//        }

        repo.save(tareaEntity);
        return mapper.toDto(tareaEntity);
    }

    public List<TareaDto> listarTareasService() {
        List<TareaEntity> listaTareas = repo.findAll();
        List<TareaDto> listaTareasDto = new ArrayList<>();
//        for (int i = 0 ; i < listaTareas.size() ; i++) {
//            listaTareasDto.add(mapper.toDto(listaTareas.get(i)));
//        }
        // Con for-each
//        System.out.println(listaTareas);
        for (TareaEntity tareaEntity : listaTareas) {
            listaTareasDto.add(mapper.toDto(tareaEntity));
        }
        return listaTareasDto;
    }

    public TareaDto obtenerTareaPorIdService(Long id) {
        TareaEntity tareaEntity = repo.findById(id).orElseThrow(() -> new TareaNotFoundException(id));  // No se puede directamnete mapper.toDto(repo.findById(id)) porque repo.findById(id) retorna un Optional<TareaEntity> pero mapper .toDto espera un TareaEntity
        return mapper.toDto(tareaEntity);
    }

    public void eliminarTareaPorIdService(Long id) {
        if (!repo.existsById(id)) {
            throw new TareaNotFoundException(id);
        }
        repo.deleteById(id);
    }

    @Transactional
    public TareaDto actualizarTareaService(Long tarea_id, ActualizarTareaDto dto) {
        TareaEntity tareaEntity = repo.findById(tarea_id).orElseThrow(() -> new TareaNotFoundException(tarea_id));

        // Las validaciones necesarias ya se hicieron en el record ActualizarTareaDto con @Valid en el controller

        mapper.updateEntityFromDto(dto, tareaEntity); // Se actualizan los campos de tareaEntity en el mapper
        repo.save(tareaEntity);

        return mapper.toDto(tareaEntity);
    }
}
