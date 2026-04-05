package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.RegistroAcceso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Repository
public class RegistroAccesoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RegistroAcceso mapRow(ResultSet rs, int rowNum) throws SQLException {
        RegistroAcceso acceso = new RegistroAcceso();
        acceso.setId(rs.getInt("id"));
        acceso.setEmpleadoId(rs.getInt("empleado_id"));
        acceso.setResultado(rs.getString("resultado"));
        acceso.setMotivo(rs.getString("motivo"));
        acceso.setTipo(rs.getString("tipo"));

        // Nuevos campos
        acceso.setArea(rs.getString("area"));

        Timestamp timestamp = rs.getTimestamp("fecha");
        acceso.setFechaHora(timestamp != null ? timestamp.toLocalDateTime() : null);

        try {
            acceso.setNombreEmpleado(rs.getString("nombre_empleado")); // Este campo requiere JOIN
        } catch (SQLException e) {
            acceso.setNombreEmpleado(null); // en caso de que no venga
        }

        return acceso;
    }

    public int registrar(RegistroAcceso acceso) {
        return jdbcTemplate.queryForObject(
                "EXEC crudAccesos @empleado_id = ?, @resultado = ?, @motivo = ?, @tipo = ?, @opcion = 1",
                new Object[]{
                        acceso.getEmpleadoId(),
                        acceso.getResultado(),
                        acceso.getMotivo(),
                        acceso.getTipo()
                },
                Integer.class
        );
    }

    public int actualizar(RegistroAcceso acceso) {
        return jdbcTemplate.queryForObject(
                "EXEC crudAccesos @id = ?, @empleado_id = ?, @resultado = ?, @motivo = ?, @tipo = ?, @opcion = 2",
                new Object[]{
                        acceso.getId(),
                        acceso.getEmpleadoId(),
                        acceso.getResultado(),
                        acceso.getMotivo(),
                        acceso.getTipo()
                },
                Integer.class
        );
    }

    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudAccesos @id = ?, @opcion = 3", id);
    }

    public List<RegistroAcceso> listarTodos() {
        // Recomendado: hacer JOIN con empleados para obtener el nombre
        String sql = """
            SELECT a.*, e.nombre AS nombre_empleado 
            FROM accesos a
            LEFT JOIN registro_empleados e ON a.empleado_id = e.id
            ORDER BY a.id DESC
        """;
        return jdbcTemplate.query(sql, this::mapRow);
    }

    public RegistroAcceso buscarPorId(int id) {
        String sql = """
            SELECT a.*, e.nombre AS nombre_empleado 
            FROM accesos a
            LEFT JOIN registro_empleados e ON a.empleado_id = e.id
            WHERE a.id = ?
        """;
        return jdbcTemplate.queryForObject(sql, new Object[]{id}, this::mapRow);
    }

    public RegistroAcceso buscarUltimoAccesoPorEmpleado(int empleadoId) {
        String sql = """
            SELECT TOP 1 a.*, e.nombre AS nombre_empleado 
            FROM accesos a
            LEFT JOIN registro_empleados e ON a.empleado_id = e.id
            WHERE a.empleado_id = ?
            ORDER BY a.id DESC
        """;
        return jdbcTemplate.queryForObject(sql, new Object[]{empleadoId}, this::mapRow);
    }
    // Cuenta accesos por resultado (ej. "Permitido" o "Denegado")
    public int contarPorResultado(String resultado) {
        String sql = "SELECT COUNT(*) FROM accesos WHERE resultado = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{resultado}, Integer.class);
    }

    // Cuenta cantidad de empleados únicos en la tabla de accesos
    public int contarUsuariosDistintos() {
        String sql = "SELECT COUNT(DISTINCT empleado_id) FROM accesos";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    // Cuenta empleados activos registrados
    public int contarTotalEmpleadosActivos() {
        String sql = "SELECT COUNT(*) FROM registro_empleados WHERE estado = 1";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    // Cuenta empleados que ya ingresaron hoy (únicos)
// Cuenta empleados que ya ingresaron hoy (únicos)
    public int contarIngresosHoy() {
        String sql = "SELECT COUNT(DISTINCT empleado_id) FROM accesos WHERE tipo = 'Entrada' AND CONVERT(DATE, fecha) = CONVERT(DATE, GETDATE())";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public List<Map<String, Object>> listarIngresosHoyConNombre() {
        String sql = """
        SELECT re.nombre AS nombre_empleado, 
               FORMAT(a.fecha, 'HH:mm:ss') AS hora_ingreso
        FROM accesos a
        INNER JOIN registro_empleados re ON a.empleado_id = re.id
        WHERE a.tipo = 'Entrada' AND CONVERT(date, a.fecha) = CONVERT(date, GETDATE())
    """;
        return jdbcTemplate.queryForList(sql);
    }
    public int contarRegistradosHoy() {
        String sql = "SELECT COUNT(*) FROM registro_empleados WHERE CONVERT(DATE, fecha_registro) = CONVERT(DATE, GETDATE())";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public List<RegistroAcceso> listarAccesosDeHoy() {
        String sql = """
        SELECT a.*, e.nombre AS nombre_empleado
        FROM accesos a
        LEFT JOIN registro_empleados e ON a.empleado_id = e.id
        WHERE CAST(a.fecha AS DATE) = CAST(GETDATE() AS DATE)
        ORDER BY a.id DESC
    """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            RegistroAcceso acceso = new RegistroAcceso();
            acceso.setId(rs.getInt("id"));
            acceso.setEmpleadoId(rs.getInt("empleado_id"));
            acceso.setResultado(rs.getString("resultado"));
            acceso.setMotivo(rs.getString("motivo"));
            acceso.setTipo(rs.getString("tipo"));
            acceso.setArea(rs.getString("area"));
            acceso.setNombreEmpleado(rs.getString("nombre_empleado"));

            Timestamp timestamp = rs.getTimestamp("fecha");
            acceso.setFechaHora(timestamp != null ? timestamp.toLocalDateTime() : null);

            return acceso;
        });
    }
}
