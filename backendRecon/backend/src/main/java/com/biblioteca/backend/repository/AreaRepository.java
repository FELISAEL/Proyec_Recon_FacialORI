package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Area;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AreaRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final String PROCEDIMIENTO = "EXEC crudAreas @id=?, @nombre_area=?, @descripcion=?, @tipo_area=?, @estado=?, @opcion=?";

    private final RowMapper<Area> mapRowToArea = new RowMapper<Area>() {
        @Override
        public Area mapRow(ResultSet rs, int rowNum) throws SQLException {
            Area area = new Area();
            area.setId(rs.getInt("id"));
            area.setNombreArea(rs.getString("nombre_area"));
            area.setDescripcion(rs.getString("descripcion"));
            area.setTipoArea(rs.getString("tipo_area"));
            area.setEstado(rs.getInt("estado"));
            return area;
        }
    };

    public Area insertar(Area area) {
        int idGenerado = jdbcTemplate.queryForObject(
                PROCEDIMIENTO,
                new Object[]{null, area.getNombreArea(), area.getDescripcion(), area.getTipoArea(), area.getEstado(), 1},
                Integer.class
        );
        area.setId(idGenerado);
        return area;
    }

    public void actualizar(Area area) {
        jdbcTemplate.update(
                PROCEDIMIENTO,
                area.getId(), area.getNombreArea(), area.getDescripcion(), area.getTipoArea(), area.getEstado(), 2
        );
    }

    public void eliminar(int id) {
        jdbcTemplate.update(
                PROCEDIMIENTO,
                id, null, null, null, null, 3
        );
    }

    public List<Area> listar() {
        return jdbcTemplate.query(
                PROCEDIMIENTO,
                new Object[]{null, null, null, null, null, 4},
                mapRowToArea
        );
    }

    public Area buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                PROCEDIMIENTO,
                new Object[]{id, null, null, null, null, 5},
                mapRowToArea
        );
    }

    public void cambiarEstado(int id, int estado) {
        jdbcTemplate.update(
                PROCEDIMIENTO,
                id, null, null, null, estado, 6
        );
    }
}
