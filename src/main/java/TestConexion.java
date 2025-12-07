import util.Conexion;

import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        System.out.println("Intentando conectar a Docker MySQL...");
        try (Connection conn = Conexion.getConnection()) {
            if (conn != null) {
                System.out.println("¡CONEXIÓN EXITOSA! La base de datos en Docker responde.");
            }
        } catch (Exception e) {
            System.err.println("Error al conectar:");
            e.printStackTrace();
        }
    }
}
