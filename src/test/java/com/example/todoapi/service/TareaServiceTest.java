package com.example.todoapi.service;

import com.example.todoapi.entity.Tarea;
import com.example.todoapi.exception.ResourceNotFoundException;
import com.example.todoapi.repository.TareaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TareaServiceTest {

    private TareaRepository tareaRepository;
    private TareaService tareaService;

    @BeforeEach
    void setUp() {
        tareaRepository = mock(TareaRepository.class);
        tareaService = new TareaService(tareaRepository);
    }

    @Test
    void deberiaObtenerTareaPorId() {
        Tarea tarea = new Tarea();
        tarea.setId(1L);
        tarea.setTitulo("Prueba");

        when(tareaRepository.findById(1L)).thenReturn(Optional.of(tarea));

        Tarea resultado = tareaService.obtenerTareaPorId(1L);

        assertEquals("Prueba", resultado.getTitulo());
        verify(tareaRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaLanzarExceptionSiNoExiste() {
        when(tareaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> tareaService.obtenerTareaPorId(1L));
    }
}
