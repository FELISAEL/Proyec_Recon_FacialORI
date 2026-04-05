package com.biblioteca.backend.model;

public class PermisoAcceso {
    private int id;
    private String puesto;
    private String areaAutorizada;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public String getAreaAutorizada() { return areaAutorizada; }
    public void setAreaAutorizada(String areaAutorizada) { this.areaAutorizada = areaAutorizada; }
}
