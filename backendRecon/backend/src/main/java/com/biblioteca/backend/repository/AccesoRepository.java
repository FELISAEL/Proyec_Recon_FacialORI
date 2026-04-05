package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Acceso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AccesoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void registrarAcceso(Acceso acceso) {
        jdbcTemplate.update(
                "EXEC registrarAcceso @nombre = ?, @estado = ?,  @area = ?",
                acceso.getNombre(), acceso.getEstado(), acceso.getArea()

        );
    }
    private Acceso mapRow(ResultSet rs, int rowNum) throws SQLException {
        Acceso a = new Acceso();
        a.setId(rs.getInt("id"));
        a.setNombre(rs.getString("nombre"));
        a.setEstado(rs.getString("estado"));
        a.setFecha(rs.getString("fecha"));
        a.setArea(rs.getString("area"));
        return a;
    }

    public List<Acceso> listarAccesos() {
        return jdbcTemplate.query(
                "SELECT TOP 50 id, nombre, estado, fecha, area FROM accesos ORDER BY fecha DESC",
                this::mapRow
        );
    }
}
