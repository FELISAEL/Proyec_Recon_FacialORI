package com.biblioteca.backend.model;

public class UsuarioAdmin {

    private int id;

    // ✅ Nombre de usuario (coincide con JSON "username")
    private String username;

    // ✅ Contraseña (coincide con JSON "password")
    private String password;

    // Rol del usuario: admin, admin1, etc.
    private String rol;

    // Estado: 1 = activo, 0 = inactivo
    private int estado;

    // Correo electrónico del usuario
    private String correo;

    // Fecha de creación (solo lectura desde la base de datos)
    private String fecha_creacion;

    // ----- Getters y Setters -----

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getEstado() {
        return estado;
    }
    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }
    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }
}
