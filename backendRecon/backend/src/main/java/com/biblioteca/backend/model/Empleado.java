package com.biblioteca.backend.model;

/**
 * Clase que representa un Empleado dentro del sistema.
 * Contiene atributos personales, laborales y de control.
 */
public class Empleado {

    // Identificador único del empleado
    private int id;

    // Nombre completo del empleado
    private String nombre;

    // Número de DPI (Documento Personal de Identificación)
    private String dpi;

    // Fecha de nacimiento del empleado (formato: YYYY-MM-DD)
    private String fechaNacimiento;

    // Género o sexo del empleado (Ej: "Masculino", "Femenino")
    private String sexo;

    // Número de teléfono
    private String telefono;

    // Correo electrónico del empleado
    private String correo;

    // Área asignada (Ej: Administración, Operativo, etc.)
    private String area;

    // Puesto o cargo que ocupa el empleado
    private String puesto;

    // Representación de su codificación facial (encoding vector)
    private String encoding;

    // Estado del empleado (1 = activo, 0 = inactivo)
    private int estado;

    // Fecha en la que fue registrado en el sistema
    private String fechaRegistro;

    // -------------------- Getters y Setters --------------------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDpi() {
        return dpi;
    }

    public void setDpi(String dpi) {
        this.dpi = dpi;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getEncoding() {
        return encoding;
    }

    public void setEncoding(String encoding) {
        this.encoding = encoding;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
