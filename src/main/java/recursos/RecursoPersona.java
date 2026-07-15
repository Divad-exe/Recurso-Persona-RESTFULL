package recursos;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import modelo.entities.Persona;
import modelo.servicios.PersonaServicio;

import java.util.List;

/**
 * Recurso REST que expone los endpoints para la entidad Persona utilizando JAX-RS.
 * Adaptado para consumir el PersonaServicio (en español) y su método listar().
 */
@Path("/personas")
public class RecursoPersona {

    private final PersonaServicio personaServicio;

    /**
     * Constructor del recurso.
     * Instanciamos el servicio de negocio directamente, conectando la capa web
     * con la capa lógica.
     */
    public RecursoPersona() {
        this.personaServicio = new PersonaServicio();
    }

    /**
     * GET /personas
     * Retorna la lista completa de personas registradas (incluyendo los datos quemados).
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response todos() {
        // Trazabilidad DCD: Llamamos a listar() como especifica el diagrama
        List<Persona> lista = personaServicio.listar();
        
        if (lista == null || lista.isEmpty()) {
            return Response.noContent().build(); // 204 No Content
        }
        return Response.ok(lista).build(); // 200 OK
    }

    /**
     * GET /personas/{cedula}
     * Busca y retorna una persona específica mediante su cédula.
     */
    @GET
    @Path("/{cedula}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscar(@PathParam("cedula") String cedula) {
        try {
            Persona p = personaServicio.buscarPorCedula(cedula);
            if (p != null) {
                return Response.ok(p).build(); // 200 OK
            }
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("No se encontró una persona con la cédula proporcionada.")
                           .build(); // 404 Not Found
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build(); // 400 Bad Request
        }
    }

    /**
     * POST /personas
     * Crea un nuevo registro de persona en la lista estática.
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response add(Persona p) {
        try {
            personaServicio.agregarCiudadano(p);
            return Response.status(Response.Status.CREATED).entity(p).build(); // 201 Created
        } catch (IllegalStateException | IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build(); // 400 Bad Request
        }
    }

    /**
     * PUT /personas/{id}
     * Actualiza los datos de una persona existente iterando en la base en memoria.
     */
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("id") Integer id, Persona p) {
        try {
            p.setId(id);
            personaServicio.actualizarRegistro(p);
            return Response.ok(p).build(); // 200 OK
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build(); // 400 Bad Request
        }
    }

    /**
     * DELETE /personas/{id}
     * Elimina un registro de la memoria por su ID.
     */
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            personaServicio.darDeBaja(id);
            return Response.noContent().build(); // 204 No Content
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build(); // 400 Bad Request
        }
    }

    /**
     * GET /personas/{cedula}/credito
     * Endpoint adicional para exponer la regla de negocio "aplicaCredito".
     */
    @GET
    @Path("/{cedula}/credito")
    @Produces(MediaType.APPLICATION_JSON)
    public Response verificarCredito(@PathParam("cedula") String cedula) {
        try {
            boolean aplica = personaServicio.aplicaCredito(cedula);
            String respuestaJson = "{\"cedula\":\"" + cedula + "\", \"aplicaCredito\":" + aplica + "}";
            return Response.ok(respuestaJson).build(); // 200 OK
        } catch (IllegalStateException | IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build(); // 400 Bad Request
        }
    }
}