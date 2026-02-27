package com.josepassera.microservicio_gestion_tareas.service;

import com.josepassera.microservicio_gestion_tareas.dto.*;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import com.josepassera.microservicio_gestion_tareas.exception.UsuarioNotFoundException;
import com.josepassera.microservicio_gestion_tareas.mapper.TareaMapper;
import com.josepassera.microservicio_gestion_tareas.mapper.UsuarioMapper;
import com.josepassera.microservicio_gestion_tareas.repository.TareaRepository;
import com.josepassera.microservicio_gestion_tareas.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
//    @Autowired ----> Se reempleaza añadiendo @RequiredArgsConstructor y final a los objs necesitados.
//                     Esto es más seguro, limpio y facilita los tests unitarios
    private final UsuarioRepository repo;

//    @Autowired
    private final TareaRepository tareaRepository;

//    @Autowired
    private final UsuarioMapper usuarioMapper;

//    @Autowired
    private final TareaMapper tareaMapper;

    // crear
    @Transactional
    public UsuarioDto crearUsuarioService (CrearUsuarioDto dto) {
        UsuarioEntity usuario = new UsuarioEntity(dto.nombre(), dto.activo(), dto.tareas());
        repo.save(usuario);
        return usuarioMapper.toDto(usuario);
    }

    // actualizar por id
    @Transactional
    public UsuarioDto actualizarUsuarioPorIdService (Long id, ActualizarUsuarioDto dto) {
        UsuarioEntity usuario = repo.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));
        usuarioMapper.updateEntityFromDto(id, dto, usuario); // la actualización de los atributos se hace en el mapper
        repo.save(usuario);
        return usuarioMapper.toDto(usuario);
    }

    // eliminar por id
    public void eliminarUsuarioPorIdService (Long id) {
        if (!repo.existsById(id)) {
            throw new UsuarioNotFoundException(id);
        }
        repo.deleteById(id);
    }

    // listar todos los usuarios
    public List<UsuarioDto> listarUsuarios () {
        List<UsuarioEntity> usuarioEntityList = repo.findAll();
        return usuarioMapper.toDto(usuarioEntityList);
    }

    // listar tareas del usuario por id
    // Esto de abajo funciona pero para obtener las tareas no es necesario cargar el usuario, puedo hacer un custom query directamente a la tabla tareas en vez de hacer la linea 60
//    public ResponseEntity<List<TareaDto>> listarTareasPorUsuarioId (Long id) {
//        UsuarioEntity usuario = repo.findById(id).orElseThrow(() -> new Usuario);
//        List<TareaEntity> tareas = usuario.getTareas();
//        return ResponseEntity.ok(tareaMapper.toDto(tareas));
//    }

    // listar tareas del usuario por id con custom query al repo de tareas llamado 'findByUsuarioId'
    public List<TareaDto> listarTareasPorUsuarioId (Long id) {
        if (!repo.existsById(id)) {
            throw new UsuarioNotFoundException(id);
        }
        List<TareaEntity> tareas = tareaRepository.findByUsuarioId(id);
        return tareaMapper.toDto(tareas);
    }

    // Mostrar usuario por id
    public UsuarioDto mostrarUsuarioPorId (Long id) {
        UsuarioEntity usuario = repo.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));
        return usuarioMapper.toDto(usuario);
    }

    // Obtener todos los usuarios con PAGINACION
    // http://localhost:8080/api/usuarios/page?page=0&size=5 -> obtiene la primera página con 5 items por página
    public Page<UsuarioEntity> listarUsuariosPaginacion (Pageable pageable) {
        return repo.findAll(pageable); // pageable contiene -> page: nro de página; size: tamaño de la página
    }

    // Retorna el número total de tareas por usuario
    public List<UsuarioTareasCountDTO> countTareasByUsuario () {
        return repo.countTareasByUsuario();
    }
}

