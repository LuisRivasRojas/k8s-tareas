package ap1.luis.rivas.service.impl;

import ap1.luis.rivas.model.Tarea;
import ap1.luis.rivas.repository.TareaRepository;
import ap1.luis.rivas.service.TareaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaServiceImpl implements TareaService {

    private final TareaRepository tareaRepository;

    public TareaServiceImpl(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @Override
    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAll();
    }

    @Override
    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }

    @Override
    public Tarea crear(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Override
    public Optional<Tarea> actualizar(Long id, Tarea tareaActualizada) {
        return tareaRepository.findById(id).map(tareaExistente -> {
            tareaExistente.setTitulo(tareaActualizada.getTitulo());
            tareaExistente.setDescripcion(tareaActualizada.getDescripcion());
            tareaExistente.setPrioridad(tareaActualizada.getPrioridad());
            tareaExistente.setCompletada(tareaActualizada.isCompletada());
            tareaExistente.setFechaVencimiento(tareaActualizada.getFechaVencimiento());
            return tareaRepository.save(tareaExistente);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
