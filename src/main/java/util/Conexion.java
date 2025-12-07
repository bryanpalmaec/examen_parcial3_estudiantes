package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Apuntamos a localhost porque estamos ejecutando esto desde fuera del contenedor
    // pero el contenedor expuso el puerto 3306
    private static final String URL = "jdbc:mysql://localhost:3306/db_estudiantes?serverTimezone=UTC";
    private static final String USER = "usuario_estudiantes";
    private static final String PASS = "password123";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MySQL", e);
        }
    }
}
