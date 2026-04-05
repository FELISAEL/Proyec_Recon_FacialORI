package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.PermisoAcceso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PermisoAccesoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private PermisoAcceso mapRow(ResultSet rs, int rowNum) throws SQLException {
        PermisoAcceso permiso = new PermisoAcceso();
        permiso.setId(rs.getInt("id"));
        permiso.setPuesto(rs.getString("puesto"));
        permiso.setAreaAutorizada(rs.getString("area_autorizada"));
        return permiso;
    }

    public int registrar(PermisoAcceso permiso) {
        return jdbcTemplate.queryForObject(
                "EXEC crudpermisos_acceso @puesto = ?, @area_autorizada = ?, @opcion = 1",
                new Object[]{permiso.getPuesto(), permiso.getAreaAutorizada()},
                Integer.class
        );
    }

    public int actualizar(PermisoAcceso permiso) {
        return jdbcTemplate.queryForObject(
                "EXEC crudpermisos_acceso @id = ?, @puesto = ?, @area_autorizada = ?, @opcion = 2",
                new Object[]{permiso.getId(), permiso.getPuesto(), permiso.getAreaAutorizada()},
                Integer.class
        );
    }

    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudpermisos_acceso @id = ?, @opcion = 3", id);
    }

    public List<PermisoAcceso> listarTodos() {
        return jdbcTemplate.query("EXEC crudpermisos_acceso @opcion = 4", this::mapRow);
    }

    public PermisoAcceso buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudpermisos_acceso @id = ?, @opcion = 5",
                new Object[]{id},
                this::mapRow
        );
    }

    public List<PermisoAcceso> buscarPorPuesto(String puesto) {
        return jdbcTemplate.query(
                "EXEC crudpermisos_acceso @puesto = ?, @opcion = 6",
                new Object[]{puesto},
                this::mapRow
        );
    }
}
