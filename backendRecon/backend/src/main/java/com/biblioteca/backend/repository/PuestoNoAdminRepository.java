package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.PuestoNoAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository // Marca esta clase como componente de repositorio para ser gestionada por Spring
public class PuestoNoAdminRepository {

    @Autowired // Inyección automática de JdbcTemplate para realizar operaciones SQL
    private JdbcTemplate jdbcTemplate;

    /**
     * Método auxiliar para mapear los datos de una fila del ResultSet a un objeto PuestoNoAdmin.
     */
    private PuestoNoAdmin mapRow(ResultSet rs, int rowNum) throws SQLException {
        PuestoNoAdmin p = new PuestoNoAdmin();
        p.setId(rs.getInt("id"));
        p.setPuesto(rs.getString("puesto"));
        return p;
    }

    /**
     * Registra un nuevo puesto no administrativo.
     * @param puesto Objeto PuestoNoAdmin con la información a guardar.
     * @return ID generado del nuevo puesto.
     */
    public int registrar(PuestoNoAdmin puesto) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosNoAdmin @puesto = ?, @opcion = 1", // Llama al SP con opción 1 (insertar)
                new Object[]{puesto.getPuesto()},
                Integer.class
        );
    }

    /**
     * Actualiza un puesto existente.
     * @param puesto Objeto con ID y nuevo nombre del puesto.
     * @return ID del puesto actualizado.
     */
    public int actualizar(PuestoNoAdmin puesto) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosNoAdmin @id = ?, @puesto = ?, @opcion = 2", // Llama al SP con opción 2 (actualizar)
                new Object[]{puesto.getId(), puesto.getPuesto()},
                Integer.class
        );
    }

    /**
     * Elimina un puesto (puede ser lógica o física según el procedimiento almacenado).
     * @param id Identificador del puesto a eliminar.
     */
    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudPuestosNoAdmin @id = ?, @opcion = 3", id); // Opción 3 = eliminar
    }

    /**
     * Lista todos los puestos registrados.
     * @return Lista de objetos PuestoNoAdmin.
     */
    public List<PuestoNoAdmin> listarTodos() {
        return jdbcTemplate.query("EXEC crudPuestosNoAdmin @opcion = 4", this::mapRow); // Opción 4 = listar
    }

    /**
     * Busca un puesto por su ID.
     * @param id ID del puesto a buscar.
     * @return Objeto PuestoNoAdmin encontrado.
     */
    public PuestoNoAdmin buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudPuestosNoAdmin @id = ?, @opcion = 5", // Opción 5 = buscar por ID
                new Object[]{id},
                this::mapRow
        );
    }
}
