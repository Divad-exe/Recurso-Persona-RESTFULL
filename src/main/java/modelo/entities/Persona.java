package modelo.entities;

import java.io.Serializable;

/**
 * Clase POJO (Plain Old Java Object) que representa a un ciudadano.
 * Estructurada para la simulación en memoria y compatible con JAX-RS.
 */
public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String nombre;
    private String cedula;
    private int edad;

    /**
     * 1. Constructor vacío.
     * Es estrictamente obligatorio para que Jersey/Jackson puedan 
     * deserializar el JSON del cliente al objeto Java en las peticiones POST y PUT.
     */
    public Persona() {
    }

    /**
     * 2. Constructor sin ID.
     * Útil cuando se crea una nueva persona desde el código y 
     * el DAO se encarga de asignarle el ID autoincremental.
     */
    public Persona(String nombre, String cedula, int edad) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
    }

    /**
     * 3. Constructor completo.
     * Obligatorio para soportar los "datos quemados" del profesor en el PersonaDAO
     * (ej. new Persona(1, "Andres", "1600121515", 32)).
     */
    public Persona(Integer id, String nombre, String cedula, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
    }

    // --- Getters y Setters ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}