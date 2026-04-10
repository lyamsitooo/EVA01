package com.taskflow.app.service;
import com.taskflow.app.model.Tarea;
import com.taskflow.app.repository.TareasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TareaService {
    @Autowired
    private TareasRepository repository;
    public Tarea crearTarea(Tarea tarea){
        return repository.guardar(tarea);
    }
    public List<Tarea> listaTareas(){
        return repository.obtenerTodas();
    }
    public Tarea actualizarTarea(Long id, Tarea nuevaData) {
        return repository.buscarPorId(id).map(tarea -> {
            tarea.setPrioridad(nuevaData.getPrioridad());
            tarea.setDescripcion(nuevaData.getDescripcion());
            tarea.setResponsable(nuevaData.getResponsable());
            return repository.guardar(tarea);
        }).orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }
    public void eliminarTarea(Long id) {
        repository.eliminar(id);
        }
        public List<Tarea> filtrarPorEstado(String estado) {
            return repository.obtenerTodas().stream()
                    .filter(t -> t.getEstado().equalsIgnoreCase(estado))
                    .collect(Collectors.toList());
        }

    public List<Tarea> listarOrdenadasPorPrioridad() {
        return repository.obtenerTodas().stream()
                .sorted((t1, t2) -> t1.getPrioridad().compareToIgnoreCase(t2.getPrioridad()))
                .collect(Collectors.toList());
    }
}



