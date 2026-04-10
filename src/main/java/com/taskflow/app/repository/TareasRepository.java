package com.taskflow.app.repository;

import com.taskflow.app.model.Tarea;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TareasRepository {

    private List<Tarea> tareas = new ArrayList<>();
    private Long nextId = 1L;

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(nextId++);
            tareas.add(tarea);
        } else {
            // Reemplaza la tarea existente si ya existe para evitar duplicados
            buscarPorId(tarea.getId()).ifPresent(existing -> tareas.remove(existing));
            tareas.add(tarea);
        }
        return tarea;
    }

    public List<Tarea> obtenerTodas() {
        return tareas;
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public boolean eliminar(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }

}
