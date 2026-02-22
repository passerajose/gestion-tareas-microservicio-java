package com.josepassera.microservicio_gestion_tareas.service;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import com.josepassera.microservicio_gestion_tareas.exception.TareaNotFoundException;
import com.josepassera.microservicio_gestion_tareas.mapper.TareaMapper;
import com.josepassera.microservicio_gestion_tareas.repository.TareaRepository;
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

    public TareaDto crearTareaService(CrearTareaDto crearTareaDto) {
        TareaEntity tareaEntity = new TareaEntity(crearTareaDto.title(), crearTareaDto.description(), false);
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
        System.out.println(listaTareas);
        for (TareaEntity tareaEntity : listaTareas) {
            listaTareasDto.add(mapper.toDto(tareaEntity));
        }
        return listaTareasDto;
    }

    public TareaDto obtenerTareaPorIdService(long id) {
        TareaEntity tareaEntity = repo.findById(id).orElseThrow(() -> new TareaNotFoundException(id));  // No se puede directamnete mapper.toDto(repo.findById(id)) porque repo.findById(id) retorna un Optional<TareaEntity> pero mapper .toDto espera un TareaEntity
        return mapper.toDto(tareaEntity);
    }

    public boolean eliminarTareaPorIdService(long id) {
        obtenerTareaPorIdService(id); // Para verificar que existe la tarea con esa ID
        repo.deleteById(id);
        return true;
    }

    public TareaDto actualizarTareaService(Long id, ActualizarTareaDto dto) {
        TareaEntity tareaEntity = mapper.toEntity(obtenerTareaPorIdService(id));

        // A parte de estas validaciones más complejas ya se hicieron validaciones a partir del record ActualizarTareaDto con @Valid en el controller
        validarDatos(dto);

        tareaEntity.setTitle(dto.title());
        tareaEntity.setDescription(dto.description());
        tareaEntity.setCreatedAt(dto.createdAt());

        repo.save(tareaEntity);

        return mapper.toDto(tareaEntity);
    }

    private void validarDatos(ActualizarTareaDto dto) {

    }
}
