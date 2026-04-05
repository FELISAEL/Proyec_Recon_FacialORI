package com.biblioteca.backend.model;

// Importaciones para validaciones
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Clase modelo que representa un intento fallido de acceso.
 * Se utiliza para mapear los datos que provienen del cliente o la base de datos.
 */
public class IntentoFallido {

        // Identificador único del intento
        private int id;

        // ID del empleado que intentó el acceso (requerido)
        @NotNull(message = "{NotNull.intentoFallido.idEmpleado}")
        private Integer idEmpleado;

        // Imagen del rostro en formato Base64 (opcional)
        private String imagenBase64;

        // Fecha y hora del intento
        private String fecha;

        // Motivo del intento fallido (requerido, mínimo 3 caracteres)
        @NotNull(message = "{NotNull.intentoFallido.motivo}")
        @Size(min = 3, message = "{Size.intentoFallido.motivo}")
        private String motivo;

        // Área que se intentó acceder (requerido, mínimo 3 y máximo 50 caracteres)
        @NotNull(message = "{NotNull.intentoFallido.area}")
        @Size(min = 3, max = 50, message = "{Size.intentoFallido.area}")
        private String area;

        // Métodos getter y setter para cada campo

        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        public Integer getIdEmpleado() {
                return idEmpleado;
        }

        public void setIdEmpleado(Integer idEmpleado) {
                this.idEmpleado = idEmpleado;
        }

        public String getImagenBase64() {
                return imagenBase64;
        }

        public void setImagenBase64(String imagenBase64) {
                this.imagenBase64 = imagenBase64;
        }

        public String getFecha() {
                return fecha;
        }

        public void setFecha(String fecha) {
                this.fecha = fecha;
        }

        public String getMotivo() {
                return motivo;
        }

        public void setMotivo(String motivo) {
                this.motivo = motivo;
        }

        public String getArea() {
                return area;
        }

        public void setArea(String area) {
                this.area = area;
        }
}
