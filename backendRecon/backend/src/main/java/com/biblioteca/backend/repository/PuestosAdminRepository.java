package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.PuestoAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PuestosAdminRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private PuestoAdmin mapRow(ResultSet rs, int rowNum) throws SQLException {
        PuestoAdmin p = new PuestoAdmin();
        p.setId(rs.getInt("id"));
        p.setPuesto(rs.getString("puesto"));
        return p;
    }

    public int registrar(PuestoAdmin puesto) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosAdmin @puesto = ?, @opcion = 1",
                new Object[]{puesto.getPuesto()},
                Integer.class
        );
    }

    public int actualizar(PuestoAdmin puesto) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosAdmin @id = ?, @puesto = ?, @opcion = 2",
                new Object[]{puesto.getId(), puesto.getPuesto()},
                Integer.class
        );
    }

    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudPuestosAdmin @id = ?, @opcion = 3", id);
    }

    public List<PuestoAdmin> listarTodos() {
        return jdbcTemplate.query("EXEC crudPuestosAdmin @opcion = 4", this::mapRow);
    }

    public PuestoAdmin buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosAdmin @id = ?, @opcion = 5",
                new Object[]{id},
                this::mapRow
        );
    }
}
