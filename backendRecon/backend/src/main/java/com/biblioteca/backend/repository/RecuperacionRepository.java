package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Recuperacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RecuperacionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public String crearSolicitud(Recuperacion rec) {
        try {
            jdbcTemplate.update("EXEC crudRecuperacion @correo=?, @telefono=?, @metodo=?, @codigo=?, @opcion=1",
                    rec.getCorreo(), rec.getTelefono(), rec.getMetodo(), rec.getCodigo());
            return "ok";
        } catch (Exception e) {
            return "error";
        }
    }

    public boolean validarCodigo(Recuperacion rec) {
        try {
            return jdbcTemplate.queryForList(
                    "EXEC crudRecuperacion @correo=?, @telefono=NULL, @metodo=NULL, @codigo=?, @opcion=2",
                    rec.getCorreo(), rec.getCodigo()
            ).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void marcarComoResuelto(Recuperacion rec) {
        jdbcTemplate.update("EXEC crudRecuperacion @correo=?, @telefono=NULL, @metodo=NULL, @codigo=?, @opcion=3",
                rec.getCorreo(), rec.getCodigo());
    }

    // ✅ Nuevo método: contar solicitudes por correo en el día actual
    public int contarSolicitudesHoy(String correo) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT COUNT(*) FROM recuperacion WHERE correo = ? AND CONVERT(date, fecha) = CONVERT(date, GETDATE())",
                    Integer.class, correo
            );
        } catch (Exception e) {
            return 0;
        }
    }
}
