package ap1.luis.rivas.service;

import ap1.luis.rivas.model.Tarea;

import java.util.List;
import java.util.Optional;

public interface TareaService {
    List<Tarea> obtenerTodas();
    Optional<Tarea> obtenerPorId(Long id);
    Tarea crear(Tarea tarea);
    Optional<Tarea> actualizar(Long id, Tarea tarea);
    boolean eliminar(Long id);
}
