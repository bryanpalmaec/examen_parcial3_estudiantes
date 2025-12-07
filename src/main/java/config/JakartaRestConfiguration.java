package config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configura la ruta base de la API.
 * Todas las URLs empezarán por: http://localhost:8080/sistema-estudiantes/api
 */
@ApplicationPath("/api")
public class JakartaRestConfiguration extends Application {
}
