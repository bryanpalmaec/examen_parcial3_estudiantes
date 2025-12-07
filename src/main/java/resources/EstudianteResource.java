package resources;

import models.Estudiante;
import services.EstudianteService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import util.ValidadorCedulaEc;

import java.util.List;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    @Inject
    private EstudianteService service;

    // 1. GET /api/estudiantes
    @GET
    public List<Estudiante> listar() {
        return service.listar();
    }

    // 2. GET /api/estudiantes/{id}
    @GET
    @Path("/{id}")
    public Response porId(@PathParam("id") Integer id) {
        return service.porId(id)
                .map(e -> Response.ok(e).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    // 3. POST /api/estudiantes (Crear)
// En el método crear (POST)
    @POST
    public Response crear(Estudiante estudiante) {
        if (!ValidadorCedulaEc.validarCedula(estudiante.getCedula())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Cédula Ecuatoriana Inválida\"}")
                    .build();
        }
        service.guardar(estudiante);
        return Response.status(Response.Status.CREATED).entity(estudiante).build();
    }

    // 4. PUT /api/estudiantes/{id} (Editar)
    @PUT
    @Path("/{id}")
    public Response editar(@PathParam("id") Integer id, Estudiante estudiante) {
        // Validación de cédula ---
        if (!ValidadorCedulaEc.validarCedula(estudiante.getCedula())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Cédula Ecuatoriana Inválida en Edición\"}")
                    .build();
        }
        // --- FIN DE VALIDACIÓN ---

        if (service.porId(id).isPresent()) {
            estudiante.setId(id);
            service.guardar(estudiante);
            return Response.ok(estudiante).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // 5. DELETE /api/estudiantes/{id} (Eliminar físico si se desea)
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        if (service.porId(id).isPresent()) {
            service.eliminar(id);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // 6. PUT /api/estudiantes/{id}/estado (Activar/Desactivar)
    // Se usa una ruta extra porque el PUT normal es para editar datos
    @PUT
    @Path("/{id}/estado")
    public Response cambiarEstado(@PathParam("id") Integer id, @QueryParam("activo") Boolean activo) {
        // Ejemplo de uso: PUT /api/estudiantes/1/estado?activo=false
        if (service.porId(id).isPresent()) {
            service.cambiarEstado(id, activo);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
