package repositories;


import models.Estudiante;
import util.Conexion;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository {

    private Connection getConnection() throws SQLException {
        return Conexion.getConnection();
    }

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        // El enunciado pide mostrar ID, nombre, correo, edad. Traemos todo.
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM estudiantes")) {
            while (rs.next()) {
                lista.add(crearEstudiante(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public Estudiante porId(Integer id) {
        Estudiante estudiante = null;
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM estudiantes WHERE id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    estudiante = crearEstudiante(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estudiante;
    }

    @Override
    public void guardar(Estudiante estudiante) {
        String sql;
        // Si tiene ID > 0 es Update
        if (estudiante.getId() != null && estudiante.getId() > 0) {
            // Actualizamos también la cédula si fuera necesario
            sql = "UPDATE estudiantes SET cedula=?, nombre=?, correo=?, edad=? WHERE id=?";
        } else {
            sql = "INSERT INTO estudiantes (cedula, nombre, correo, edad, activo) VALUES (?, ?, ?, ?, ?)";
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Ajustamos los índices de los ?
            stmt.setString(1, estudiante.getCedula());
            stmt.setString(2, estudiante.getNombre());
            stmt.setString(3, estudiante.getCorreo());
            stmt.setInt(4, estudiante.getEdad());

            if (estudiante.getId() != null && estudiante.getId() > 0) {
                stmt.setInt(5, estudiante.getId()); // Para el UPDATE (WHERE id=?)
            } else {
                stmt.setBoolean(5, true); // Para el INSERT (activo)
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(Integer id) {
        // En realidad el enunciado pide "eliminar", pero luego pide "activar/desactivar".
        // Haremos un delete fisico para cumplir con el verbo DELETE
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM estudiantes WHERE id=?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarEstado(Integer id, Boolean activo) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE estudiantes SET activo=? WHERE id=?")) {
            stmt.setBoolean(1, activo);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Estudiante crearEstudiante(ResultSet rs) throws SQLException {
        Estudiante e = new Estudiante();
        e.setId(rs.getInt("id"));
        e.setCedula(rs.getString("cedula"));
        e.setNombre(rs.getString("nombre"));
        e.setCorreo(rs.getString("correo"));
        e.setEdad(rs.getInt("edad"));
        e.setActivo(rs.getBoolean("activo"));
        return e;
    }
}
