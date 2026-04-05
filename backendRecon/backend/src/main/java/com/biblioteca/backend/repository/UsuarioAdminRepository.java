package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.UsuarioAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UsuarioAdminRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Mapea una fila del ResultSet a un objeto UsuarioAdmin
    private UsuarioAdmin mapRow(ResultSet rs, int rowNum) throws SQLException {
        UsuarioAdmin u = new UsuarioAdmin();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password_hash"));
        u.setRol(rs.getString("rol"));
        u.setEstado(rs.getInt("estado"));
        u.setCorreo(rs.getString("correo"));
        u.setFecha_creacion(rs.getString("fecha_creacion"));
        return u;
    }

    // Verifica si un correo ya está registrado
    public boolean correoExiste(String correo) {
        String sql = "SELECT COUNT(*) FROM usuarios_admin WHERE correo = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, correo);
        return count != null && count > 0;
    }

    // Verifica si un nombre de usuario ya existe
    public boolean usernameExiste(String username) {
        String sql = "SELECT COUNT(*) FROM usuarios_admin WHERE username = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);
        return count != null && count > 0;
    }

    // Inserta un nuevo usuario
    public int registrar(UsuarioAdmin usuario) {
        if (correoExiste(usuario.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado.");
        }
        if (usernameExiste(usuario.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está registrado.");
        }

        return jdbcTemplate.queryForObject(
                "EXEC crudUsuariosAdmin @username = ?, @password_hash = ?, @rol = ?, @estado = ?, @correo = ?, @opcion = 1",
                new Object[] {
                        usuario.getUsername(),
                        usuario.getPassword(),
                        usuario.getRol(),
                        usuario.getEstado(),
                        usuario.getCorreo()
                },
                Integer.class
        );
    }

    // Actualiza un usuario existente
    public int actualizar(UsuarioAdmin usuario) {
        String sqlVerificar = "SELECT COUNT(*) FROM usuarios_admin WHERE correo = ? AND id <> ?";
        Integer existe = jdbcTemplate.queryForObject(sqlVerificar, new Object[]{usuario.getCorreo(), usuario.getId()}, Integer.class);

        if (existe != null && existe > 0) {
            throw new RuntimeException("El correo ya está en uso por otro usuario.");
        }

        return jdbcTemplate.queryForObject(
                "EXEC crudUsuariosAdmin @id = ?, @username = ?, @password_hash = ?, @rol = ?, @estado = ?, @correo = ?, @opcion = 2",
                new Object[] {
                        usuario.getId(),
                        usuario.getUsername(),
                        usuario.getPassword(),
                        usuario.getRol(),
                        usuario.getEstado(),
                        usuario.getCorreo()
                },
                Integer.class
        );
    }

    // Eliminación lógica
    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudUsuariosAdmin @id = ?, @opcion = 3", id);
    }

    // Lista todos los usuarios activos
    public List<UsuarioAdmin> listarTodos() {
        return jdbcTemplate.query("EXEC crudUsuariosAdmin @opcion = 4", this::mapRow);
    }

    // Busca un usuario por ID
    public UsuarioAdmin buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudUsuariosAdmin @id = ?, @opcion = 5",
                new Object[]{id},
                this::mapRow
        );
    }

    // Actualiza la contraseña por correo electrónico
    public boolean actualizarContrasenaPorCorreo(String correo, String nuevaContrasena) {
        try {
            jdbcTemplate.update(
                    "EXEC crudUsuariosAdmin @correo = ?, @password_hash = ?, @opcion = 6",
                    correo, nuevaContrasena
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Verifica login con username y password
    public UsuarioAdmin login(String username, String password) {
        String sql = "SELECT * FROM usuarios_admin WHERE username = ? AND password_hash = ? AND estado = 1";
        List<UsuarioAdmin> resultado = jdbcTemplate.query(sql, new Object[]{username, password}, this::mapRow);
        return resultado.isEmpty() ? null : resultado.get(0);
    }
    // 🆕 Obtener la contraseña actual por correo
    public String obtenerPasswordPorCorreo(String correo) {
        try {
            String sql = "SELECT password_hash FROM usuarios_admin WHERE correo = ?";
            return jdbcTemplate.queryForObject(sql, String.class, correo);
        } catch (Exception e) {
            return null; // Retorna null si no encuentra el correo
        }
    }

}
