package com.example.todoapi.service;

import com.example.todoapi.entity.Tarea;
import com.example.todoapi.exception.ResourceNotFoundException;
import com.example.todoapi.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Tarea crearTarea(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    public List<Tarea> obtenerTodasLasTareas() {
        return tareaRepository.findAll();
    }

    public Tarea obtenerTareaPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    public Tarea actualizarTarea(Long id, Tarea solicitud) {
        Tarea tareaExistente = obtenerTareaPorId(id);
        tareaExistente.setTitulo(solicitud.getTitulo());
        tareaExistente.setDescripcion(solicitud.getDescripcion());
        tareaExistente.setCompletada(solicitud.isCompletada());
        return tareaRepository.save(tareaExistente);
    }

    public void eliminarTarea(Long id) {
        Tarea tarea = obtenerTareaPorId(id);
        tareaRepository.delete(tarea);
    }
}
