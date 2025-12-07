package services;

import models.Estudiante;
import repositories.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository repository;

    public List<Estudiante> listar() {
        return repository.listar();
    }

    public Optional<Estudiante> porId(Integer id) {
        return Optional.ofNullable(repository.porId(id));
    }

    public void guardar(Estudiante estudiante) {
        repository.guardar(estudiante);
    }

    public void eliminar(Integer id) {
        repository.eliminar(id);
    }

    public void cambiarEstado(Integer id, Boolean estado) {
        repository.actualizarEstado(id, estado);
    }
}
