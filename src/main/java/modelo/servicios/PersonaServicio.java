package modelo.servicios;

import modelo.dao.PersonaDAO;
import modelo.entities.Persona;

import java.util.List;

/**
 * Servicio principal para la gestión de entidades Persona.
 * (Nombrado en español para coincidir con el proyecto del profesor).
 */
public class PersonaServicio {

    private final PersonaDAO personaDAO;

    public PersonaServicio() {
        // Instanciamos el DAO directamente
        this.personaDAO = new PersonaDAO();
    }

    /**
     * Busca una persona delegando la tarea al DAO.
     */
    public Persona buscarPorCedula(String cedula) {
        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("La cédula no puede estar vacía.");
        }
        return personaDAO.getByCedula(cedula);
    }

    /**
     * Agrega un nuevo ciudadano.
     */
    public void agregarCiudadano(Persona p) {
        Persona existente = personaDAO.getByCedula(p.getCedula());
        if (existente != null) {
            throw new IllegalStateException("Ya existe un ciudadano con la cédula: " + p.getCedula());
        }
        personaDAO.create(p);
    }

    /**
     * Actualiza un registro existente.
     */
    public void actualizarRegistro(Persona p) {
        if (p.getId() == null) {
            throw new IllegalArgumentException("El ID es obligatorio para actualizar.");
        }
        personaDAO.update(p);
    }

    /**
     * Da de baja un registro.
     */
    public void darDeBaja(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID no es válido.");
        }
        personaDAO.delete(id);
    }

    /**
     * Regla de negocio: Evalúa si un ciudadano aplica para un crédito.
     */
    public boolean aplicaCredito(String cedula) {
        Persona p = buscarPorCedula(cedula);
        if (p == null) {
            throw new IllegalStateException("Persona no encontrada.");
        }
        // Aplica si tiene 18 años o más
        return p.getEdad() >= 18;
    }

    /**
     * Recupera todos los registros actuales.
     * Nombre actualizado a listar() para respetar el diagrama de diseño.
     */
    public List<Persona> listar() {
        return personaDAO.getAll();
    }
} 