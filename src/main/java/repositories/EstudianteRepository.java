package repositories;

import models.Estudiante;
import java.util.List;

public interface EstudianteRepository {
    List<Estudiante> listar();
    Estudiante porId(Integer id);
    void guardar(Estudiante estudiante);
    void eliminar(Integer id);
    void actualizarEstado(Integer id, Boolean activo);
}
