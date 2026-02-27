package com.josepassera.microservicio_gestion_tareas.service;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import com.josepassera.microservicio_gestion_tareas.mapper.TareaMapper;
import com.josepassera.microservicio_gestion_tareas.repository.TareaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class TareaServiceTest {
    @Mock
    private TareaRepository repository;

    @Mock
    private TareaMapper mapper;

    @InjectMocks
    private TareaService service;

    // crearTareaService
    // actualizarTareaPorIdService
    // eliminarTareaPorIdService

    @Test
    public void crearTareaService() {
        // Arrange - preparar datos
        UsuarioEntity usuario = new UsuarioEntity("nombre", true, null);
        usuario.setId(1L);
        CrearTareaDto crearTareaDto = new CrearTareaDto("titulo", "descripcion");
        TareaEntity tareaGuardada = new TareaEntity("titulo", "descripcion", false, usuario);
        tareaGuardada.setId(1L);
        TareaDto tareaDto = new TareaDto(1L, "titulo", "descripcion", false, LocalDateTime.now(), usuario);

        when(repository.save(any(TareaEntity.class))).thenReturn(tareaGuardada);
        when(mapper.toDto(any(TareaEntity.class))).thenReturn(tareaDto);

        // Act - ejecución
        TareaDto resultado = service.crearTareaService(1L, crearTareaDto);

        // Assert - verificar datos
        assertNotNull(resultado);
        assertEquals("titulo", resultado.getTitle());
        assertEquals("descripcion", resultado.getDescription());
        verify(repository).save(any(TareaEntity.class)); // verificar si se hizo el proceso de guardado en el mock de la BD
    }

    @Test
    public void actualizarTareaPorIdService() {
        // Arrange - prepearar datos
        UsuarioEntity usuario = new UsuarioEntity("nombre", true, null);
        usuario.setId(1L);
        ActualizarTareaDto nuevaDto = new ActualizarTareaDto("neuvaDto", "descripcionDto", LocalDateTime.now());
        TareaEntity existente = new TareaEntity("existente", "descripcion", false, usuario);
        existente.setId(1L);

        TareaDto dtoExistente = new TareaDto(1L, "old", "oldDesc", false, LocalDateTime.now(), usuario);
        TareaDto dtoFinal = new TareaDto(1L, "nuevo", "desc", false, LocalDateTime.now(), usuario);

        // se debe seguir también las conversiones entre dtos y entities que se hacen en el método real. Tres veces se hacen conversiones en este caso
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(mapper.toDto(existente)).thenReturn(dtoExistente);
        when(mapper.toEntity(dtoExistente)).thenReturn(existente);
        when(mapper.toDto(existente)).thenReturn(dtoFinal);

        // Act - ejecución
        TareaDto resultado = service.actualizarTareaService(1L, nuevaDto);

        // Assert - verificar
        assertEquals("nuevaDto", resultado.getTitle());
        assertEquals("descripcionDto", resultado.getDescription());
        verify(repository).save(existente);
    }

    @Test
    public void eliminarTareaPorIdService() {
        // Arrange - preparar datos
        when(repository.existsById(1L)).thenReturn(true);

        // Act - ejecución
        service.eliminarTareaPorIdService(1L);

        // Assert - verificar
        verify(repository).deleteById(1L);
    }
}
