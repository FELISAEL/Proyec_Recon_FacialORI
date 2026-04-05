package com.biblioteca.backend.model;

/**
 * Modelo que representa un Puesto No Administrativo dentro del sistema.
 * Se utiliza principalmente para la gestión de empleados operativos.
 */
public class PuestoNoAdmin {

    // Identificador único del puesto
    private int id;

    // Nombre o descripción del puesto (ej. "Piloto", "Guardia", etc.)
    private String puesto;

    // Getter del ID del puesto
    public int getId() {
        return id;
    }

    // Setter del ID del puesto
    public void setId(int id) {
        this.id = id;
    }

    // Getter del nombre del puesto
    public String getPuesto() {
        return puesto;
    }

    // Setter del nombre del puesto
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}
