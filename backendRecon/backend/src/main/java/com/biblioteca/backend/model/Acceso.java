package com.biblioteca.backend.model;

public class Acceso {
    private String nombre;
    private String estado;
    private int id;
    private String fecha;
    private String area;

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
}
