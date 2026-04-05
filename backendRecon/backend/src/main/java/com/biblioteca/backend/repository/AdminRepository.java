package com.biblioteca.backend.repository;

import com.biblioteca.backend.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AdminRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean existeUsuario(String usuario) {
        String sql = "SELECT COUNT(*) FROM administradores WHERE usuario = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, usuario);
        return count != null && count > 0;
    }

    // Mapeo de fila a objeto Admin
    private Admin mapRow(ResultSet rs, int rowNum) throws SQLException {
        Admin admin = new Admin();
        admin.setId(rs.getInt("id"));
        admin.setUsuario(rs.getString("usuario"));
        admin.setContrasena(rs.getString("contrasena"));
        return admin;
    }

    // CRUD usando el procedimiento almacenado crudAdministradores

    public int registrar(Admin admin) {
        return jdbcTemplate.queryForObject(
                "EXEC crudAdministradores @usuario=?, @contrasena=?, @opcion=1",
                new Object[]{admin.getUsuario(), admin.getContrasena()},
                Integer.class
        );
    }

    public void actualizar(Admin admin) {
        jdbcTemplate.update(
                "EXEC crudAdministradores @id=?, @usuario=?, @contrasena=?, @opcion=2",
                admin.getId(), admin.getUsuario(), admin.getContrasena()
        );
    }

    public void eliminar(int id) {
        jdbcTemplate.update("EXEC crudAdministradores @id=?, @opcion=3", id);
    }

    public List<Admin> listar() {
        return jdbcTemplate.query("EXEC crudAdministradores @opcion=4", this::mapRow);
    }

    public Admin buscarPorId(int id) {
        return jdbcTemplate.queryForObject(
                "EXEC crudAdministradores @id=?, @opcion=5",
                new Object[]{id},
                this::mapRow
        );
    }

    // Validación directa (retorna booleano)
    public boolean validarAdmin(String usuario, String contrasena) {
        String sql = "SELECT COUNT(*) FROM administradores WHERE usuario = ? AND contrasena = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, usuario, contrasena);
        return count != null && count > 0;
    }

    // ✅ Nuevo método login que devuelve el objeto Admin completo o null
    public Admin login(String usuario, String contrasena) {
        String sql = "SELECT * FROM administradores WHERE usuario = ? AND contrasena = ?";
        List<Admin> admins = jdbcTemplate.query(sql, new Object[]{usuario, contrasena}, this::mapRow);
        if (!admins.isEmpty()) {
            return admins.get(0);
        }
        return null;
    }
}
