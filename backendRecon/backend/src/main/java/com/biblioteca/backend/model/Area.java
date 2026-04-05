package com.biblioteca.backend.model;

public class Area {
    private int id;
    private String nombreArea;
    private String descripcion;
    private String tipoArea; // 'admin' o 'no_admin'
    private int estado;

    // Constructor vacío
    public Area() {}

    // Constructor completo
    public Area(int id, String nombreArea, String descripcion, String tipoArea, int estado) {
        this.id = id;
        this.nombreArea = nombreArea;
        this.descripcion = descripcion;
        this.tipoArea = tipoArea;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() {return id;
    }
    public void setId(int id) {this.id = id;
    }

    public String getNombreArea() {return nombreArea;
    }
    public void setNombreArea(String nombreArea) {this.nombreArea = nombreArea;
    }

    public String getDescripcion() {return descripcion;
    }
    public void setDescripcion(String descripcion) {this.descripcion = descripcion;
    }

    public String getTipoArea() {return tipoArea;
    }
    public void setTipoArea(String tipoArea) {this.tipoArea = tipoArea;
    }

    public int getEstado() {return estado;
    }
    public void setEstado(int estado) {this.estado = estado;
    }
}
