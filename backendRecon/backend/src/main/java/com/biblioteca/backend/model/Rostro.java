package com.biblioteca.backend.model;

public class Rostro {
    private int id;
    private String nombre;
    private String encoding;
    private int estado;
    private String area;

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEncoding() { return encoding; }
    public void setEncoding(String encoding) { this.encoding = encoding; }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }

    public String getArea() { return area; }  //
    public void setArea(String area) { this.area = area; }
}
