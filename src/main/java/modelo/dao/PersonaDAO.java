package modelo.dao;

import modelo.entities.Persona;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la entidad Persona.
 * Implementa una base de datos "quemada" (simulada en memoria) 
 * siguiendo el estilo de programación requerido por la cátedra.
 */
public class PersonaDAO {

    // Lista estática que actúa como nuestra base de datos en memoria
    private static List<Persona> personas = new ArrayList<>();

    public PersonaDAO() {
        // Constructor vacío
    }

    /**
     * Añade una nueva persona a la lista estática.
     */
    public void create(Persona p) {
        // Asignamos un ID simulado basado en el tamaño de la lista para evitar nulos
        if (p.getId() == null) {
            p.setId(personas.size() + 1);
        }
        personas.add(p);
    }

    /**
     * Actualiza una entidad iterando con un ciclo for clásico.
     * CORRECCIÓN APLICADA: Se asigna el nombre correctamente, no la cédula.
     */
    public void update(Persona p) {
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getId() == p.getId()) {
                personas.get(i).setCedula(p.getCedula());
                personas.get(i).setNombre(p.getNombre()); // Bug del profesor corregido aquí
                personas.get(i).setEdad(p.getEdad());
            }
        }
    }

    /**
     * Elimina un registro iterando con un ciclo for clásico.
     * CORRECCIÓN APLICADA: Se añadió un 'break' para evitar desbordamiento de memoria al modificar la lista.
     */
    public void delete(int id) {
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getId() == id) {
                personas.remove(i);
                break; // Bug del profesor corregido aquí
            }
        }
    }

    /**
     * Busca por cédula utilizando un for-each, tal como lo hizo el profesor.
     */
    public Persona getByCedula(String cedula) {
        for (Persona persona : personas) {
            if (persona.getCedula().equals(cedula)) {
                return persona;
            }
        }
        return null; // Si no lo encuentra, retorna nulo
    }

    /**
     * Retorna todos los registros. Si la lista está vacía, quema datos iniciales.
     */
    public List<Persona> getAll() {
        if (personas.isEmpty()) { 
            personas.add(new Persona(1, "Andres", "1728199884", 22));
            personas.add(new Persona(2, "Ruben", "1628172845", 17));
        }
        return personas;
    }
}