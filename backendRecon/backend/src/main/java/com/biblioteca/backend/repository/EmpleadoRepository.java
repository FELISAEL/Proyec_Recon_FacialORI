package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository  // Marca la clase como un componente de acceso a datos
public class EmpleadoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;  // Inyección de dependencia para ejecutar consultas SQL

    // Mapea una fila del ResultSet a un objeto Empleado
    private Empleado mapRow(ResultSet rs, int rowNum) throws SQLException {
        Empleado e = new Empleado();
        e.setId(rs.getInt("id"));
        e.setNombre(rs.getString("nombre"));
        e.setDpi(rs.getString("dpi"));
        e.setFechaNacimiento(rs.getString("fecha_nacimiento"));
        e.setSexo(rs.getString("sexo"));
        e.setTelefono(rs.getString("telefono"));
        e.setCorreo(rs.getString("correo"));
        e.setArea(rs.getString("area"));
        e.setPuesto(rs.getString("puesto"));
        e.setEncoding(rs.getString("encoding"));
        e.setEstado(rs.getInt("estado"));
        e.setFechaRegistro(rs.getString("fecha_registro"));
        return e;
    }

    // Inserta un nuevo empleado en la base de datos usando un procedimiento almacenado
    public int crear(Empleado emp) {
        return jdbcTemplate.queryForObject(
                "EXEC crudRegistroEmpleados @nombre = ?, @dpi = ?, @fecha_nacimiento = ?, @sexo = ?, @telefono = ?, @correo = ?, @area = ?, @puesto = ?, @encoding = ?, @estado = ?, @opcion = 1",
                new Object[]{
                        emp.getNombre(),
                        emp.getDpi(),
                        emp.getFechaNacimiento(),
                        emp.getSexo(),
                        emp.getTelefono(),
                        emp.getCorreo(),
                        emp.getArea(),
                        emp.getPuesto(),
                        emp.getEncoding(),
                        emp.getEstado()
                },
                Integer.class
        );
    }

    // Obtiene todos los empleados registrados
    public List<Empleado> listarTodos() {
        return jdbcTemplate.query("EXEC crudRegistroEmpleados @opcion = 4", this::mapRow);
    }

    // Busca un empleado por ID
    public Empleado buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudRegistroEmpleados @id = ?, @opcion = 5",
                new Object[]{id},
                this::mapRow
        );
    }

    // Actualiza los datos de un empleado
    public int actualizar(Empleado emp) {
        return jdbcTemplate.queryForObject(
                "EXEC crudRegistroEmpleados @id = ?, @nombre = ?, @dpi = ?, @fecha_nacimiento = ?, @sexo = ?, @telefono = ?, @correo = ?, @area = ?, @puesto = ?, @encoding = ?, @estado = ?, @opcion = 2",
                new Object[]{
                        emp.getId(),
                        emp.getNombre(),
                        emp.getDpi(),
                        emp.getFechaNacimiento(),
                        emp.getSexo(),
                        emp.getTelefono(),
                        emp.getCorreo(),
                        emp.getArea(),
                        emp.getPuesto(),
                        emp.getEncoding(),
                        emp.getEstado()
                },
                Integer.class
        );
    }

    // Elimina lógicamente un empleado
    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudRegistroEmpleados @id = ?, @opcion = 3", id);
    }

    // Verifica un empleado por medio de encoding facial
    public Empleado verificarPorEncoding(String encodingNuevo) {
        List<Empleado> empleados = listarTodos();
        List<Double> encodingActual = parseEncoding(encodingNuevo);

        for (Empleado e : empleados) {
            if (e.getEncoding() == null || e.getEncoding().isEmpty()) continue;

            List<Double> encodingBD = parseEncoding(e.getEncoding());

            if (compararEncodings(encodingActual, encodingBD)) {
                return e;
            }
        }

        return new Empleado();  // Si no hay coincidencia, retorna objeto vacío
    }

    // Convierte un String de encoding (formato "[n1, n2, ...]") a una lista de Doubles
    private List<Double> parseEncoding(String encodingStr) {
        encodingStr = encodingStr.replace("[", "").replace("]", "").trim();
        String[] parts = encodingStr.split(",");
        List<Double> result = new ArrayList<>();
        for (String part : parts) {
            try {
                result.add(Double.parseDouble(part.trim()));
            } catch (NumberFormatException ignored) {}  // Ignora valores inválidos
        }
        return result;
    }

    // Compara dos listas de encoding facial usando distancia euclidiana
    private boolean compararEncodings(List<Double> a, List<Double> b) {
        if (a.size() != b.size()) return false;
        double suma = 0;
        for (int i = 0; i < a.size(); i++) {
            suma += Math.pow(a.get(i) - b.get(i), 2);
        }
        double distancia = Math.sqrt(suma);
        return distancia < 0.6; // Umbral definido para considerar una coincidencia
    }

    // Lista empleados registrados el día de hoy
    public List<Empleado> listarRegistradosHoy() {
        String sql = "SELECT * FROM registro_empleados WHERE CAST(fecha_registro AS DATE) = CAST(GETDATE() AS DATE)";
        return jdbcTemplate.query(sql, this::mapRow);
    }

}
