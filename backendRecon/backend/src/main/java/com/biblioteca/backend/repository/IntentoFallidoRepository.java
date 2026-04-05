package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.IntentoFallido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Repositorio encargado de las operaciones de acceso a datos
 * para la entidad IntentoFallido usando JdbcTemplate y procedimientos almacenados.
 */
@Repository
public class IntentoFallidoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * Mapea una fila del ResultSet a un objeto IntentoFallido.
     */
    private IntentoFallido mapRow(ResultSet rs, int rowNum) throws SQLException {
        IntentoFallido intento = new IntentoFallido();
        intento.setId(rs.getInt("id"));
        intento.setIdEmpleado(rs.getObject("id_empleado") != null ? rs.getInt("id_empleado") : null);  // ✅ NUEVO
        intento.setImagenBase64(rs.getString("imagen_base64"));
        intento.setFecha(rs.getString("fecha"));
        intento.setMotivo(rs.getString("motivo"));
        intento.setArea(rs.getString("area"));
        return intento;
    }

    /**
     * Inserta un nuevo intento fallido usando el procedimiento almacenado.
     * @param intento Datos del intento a registrar.
     * @return ID generado.
     */
    public int registrar(IntentoFallido intento) {
        return jdbcTemplate.queryForObject(
                "EXEC crudIntentosFallidos ?, ?, ?, ?, ?, ?",
                new Object[]{
                        null,                          // @id (no se usa al insertar)
                        intento.getIdEmpleado(),       // @id_empleado
                        intento.getImagenBase64(),     // @imagen_base64
                        intento.getMotivo(),           // @motivo
                        intento.getArea(),             // @area
                        1                               // @opcion (1 = insertar)
                },
                Integer.class
        );
    }

    /**
     * Actualiza un intento existente.
     * @param intento Objeto con los nuevos datos.
     * @return 1 si fue exitoso.
     */
    public int actualizar(IntentoFallido intento) {
        return jdbcTemplate.queryForObject(
                "EXEC crudIntentosFallidos @id = ?, @imagen_base64 = ?, @motivo = ?, @area = ?, @opcion = 2",
                new Object[]{
                        intento.getId(),
                        intento.getImagenBase64(),
                        intento.getMotivo(),
                        intento.getArea()
                },
                Integer.class
        );
    }

    /**
     * Elimina un intento fallido de forma lógica (dependiendo de la implementación del SP).
     * @param id Identificador del intento.
     */
    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudIntentosFallidos @id = ?, @opcion = 3", id);
    }

    /**
     * Lista todos los intentos fallidos.
     * @return Lista de objetos IntentoFallido.
     */
    public List<IntentoFallido> listarTodos() {
        return jdbcTemplate.query("EXEC crudIntentosFallidos @opcion = 6", this::mapRow);
    }

    /**
     * Busca un intento fallido por su ID.
     * @param id ID del intento.
     * @return Objeto IntentoFallido correspondiente.
     */
    public IntentoFallido buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudIntentosFallidos @id = ?, @opcion = 5",
                new Object[]{ id },
                this::mapRow
        );
    }

    /**
     * Lista los intentos fallidos ocurridos en la fecha actual.
     * @return Lista de objetos IntentoFallido del día.
     */
    public List<IntentoFallido> listarHoy() {
        String sql = """
        SELECT * FROM intentos_fallidos 
        WHERE CONVERT(date, fecha) = CONVERT(date, GETDATE())
        ORDER BY fecha DESC
        """;
        return jdbcTemplate.query(sql, this::mapRow);
    }

    /**
     * Lista todos los intentos fallidos con nombre del empleado (resultado extendido).
     * @return Lista de mapas (columnas y valores).
     */
    public List<Map<String, Object>> listarIntentosConNombre() {
        return jdbcTemplate.queryForList("EXEC crudIntentosFallidos @opcion = 6");
    }
}
