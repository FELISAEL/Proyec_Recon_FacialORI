package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Rostro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class RostroRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Rostro mapRow(ResultSet rs, int rowNum) throws SQLException {
        Rostro r = new Rostro();
        r.setId(rs.getInt("id"));
        r.setNombre(rs.getString("nombre"));
        r.setEncoding(rs.getString("encoding"));
        r.setEstado(rs.getInt("estado"));
        r.setArea(rs.getString("area"));
        return r;
    }

    public int crear(Rostro rostro) {
        return jdbcTemplate.queryForObject(
                "EXEC crudRostros @nombre = ?, @encoding = ?, @area = ?, @opcion = 1",
                new Object[]{rostro.getNombre(), rostro.getEncoding(), rostro.getArea()},
                Integer.class
        );
    }

    public List<Rostro> listarTodos() {
        return jdbcTemplate.query(
                "EXEC crudRostros @opcion = 4",
                this::mapRow
        );
    }

    public Rostro buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudRostros @id = ?, @opcion = 5",
                new Object[]{id},
                this::mapRow
        );
    }

}
