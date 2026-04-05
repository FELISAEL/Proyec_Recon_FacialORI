package com.biblioteca.backend.service;

import com.biblioteca.backend.model.UsuarioAdmin;
import com.biblioteca.backend.repository.UsuarioAdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioAdminService {

    @Autowired
    private UsuarioAdminRepository usuariosAdminRepository;

    // Registrar nuevo usuario administrador
    public int registrar(UsuarioAdmin usuario) {
        return usuariosAdminRepository.registrar(usuario);
    }

    // Actualizar datos de administrador
// Actualizar datos de administrador
    public int actualizar(UsuarioAdmin usuario) {
        // Verifica si la contraseña viene vacía
        if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
            // Obtiene la contraseña actual de la BD y la mantiene
            String actual = usuariosAdminRepository.obtenerPasswordPorCorreo(usuario.getCorreo());
            usuario.setPassword(actual);
        }
        return usuariosAdminRepository.actualizar(usuario);
    }


    // Eliminar (lógicamente) un administrador
    public void eliminar(int id) {
        usuariosAdminRepository.eliminar(id);
    }

    // Listar todos los administradores activos
    public List<UsuarioAdmin> listarTodos() {
        return usuariosAdminRepository.listarTodos();
    }

    // Buscar administrador por su ID
    public UsuarioAdmin buscarPorId(int id) {
        return usuariosAdminRepository.buscarPorId(id);
    }

    // Actualizar contraseña usando el correo
    public boolean actualizarContrasenaPorCorreo(String correo, String nuevaContrasena) {
        return usuariosAdminRepository.actualizarContrasenaPorCorreo(correo, nuevaContrasena);
    }

    // Login de administrador por username y password
    public UsuarioAdmin login(String username, String password) {
        return usuariosAdminRepository.login(username, password);
    }

    // Verifica si un correo ya fue registrado
    public boolean correoYaRegistrado(String correo) {
        return usuariosAdminRepository.correoExiste(correo);
    }

    // Verifica si un usuario está activo y tiene un rol específico
    public boolean usuarioActivo(String username, String rolEsperado) {
        UsuarioAdmin admin = usuariosAdminRepository.login(username, ""); // solo verifica existencia
        return admin != null && admin.getEstado() == 1 && admin.getRol().equals(rolEsperado);
    }

    // 🆕 NUEVO: Obtener contraseña actual por correo
    public String obtenerPasswordPorCorreo(String correo) {
        return usuariosAdminRepository.obtenerPasswordPorCorreo(correo);
    }

    @Autowired
    private EmailService emailService;

    // 🆕 NUEVO: Enviar contraseña actual al correo
    public void enviarPasswordPorCorreo(String correo, String password) {
        String asunto = "Tu contraseña actual - Seguridad Global S.A.";
        String cuerpo = "Tu contraseña actual es: " + password + "\n\n" +
                "Si no solicitaste esta información, ignora este mensaje.\n\n" +
                "Sistema de Control de Accesos - Seguridad Global S.A.";

        emailService.enviarCodigo(correo, cuerpo);
    }
}
