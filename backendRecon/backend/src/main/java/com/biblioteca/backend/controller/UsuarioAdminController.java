package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.UsuarioAdmin;
import com.biblioteca.backend.service.UsuarioAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios-admin")
@CrossOrigin(origins = "*")
public class UsuarioAdminController {

    @Autowired
    private UsuarioAdminService usuarioAdminService;

    // REGISTRO
    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody UsuarioAdmin usuario) {
        try {
            if (usuario.getEstado() != 0 && usuario.getEstado() != 1) {
                usuario.setEstado(1);
            }

            int id = usuarioAdminService.registrar(usuario);
            return ResponseEntity.ok().body(Map.of("mensaje", "Usuario registrado con ID: " + id));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno al registrar");
        }
    }

    // ACTUALIZAR
    @PutMapping
    public ResponseEntity<?> actualizar(@RequestBody UsuarioAdmin usuario) {
        try {
            int id = usuarioAdminService.actualizar(usuario);
            return ResponseEntity.ok().body("Usuario actualizado con ID: " + id);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno al actualizar");
        }
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        usuarioAdminService.eliminar(id);
    }

    @GetMapping
    public List<UsuarioAdmin> listarTodos() {
        return usuarioAdminService.listarTodos();
    }

    @GetMapping("/{id}")
    public UsuarioAdmin buscarPorId(@PathVariable int id) {
        return usuarioAdminService.buscarPorId(id);
    }

    // Verificar si un correo ya está registrado
    @GetMapping("/correo-existe")
    public ResponseEntity<?> verificarCorreo(@RequestParam String correo) {
        boolean existe = usuarioAdminService.correoYaRegistrado(correo);
        return ResponseEntity.ok(existe);
    }

    // Verificar si un usuario está activo con el rol esperado
    @GetMapping("/usuario-activo")
    public ResponseEntity<?> usuarioActivo(@RequestParam String usuario, @RequestParam String rol) {
        boolean activo = usuarioAdminService.usuarioActivo(usuario, rol);
        return ResponseEntity.ok(activo);
    }

    // ACTUALIZAR CONTRASEÑA — versión corregida
    @PutMapping("/actualizar-contrasena")
    public ResponseEntity<?> actualizarContrasena(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String nueva = body.get("contraseña");

        if (correo == null || nueva == null) {
            return ResponseEntity.badRequest().body("Faltan datos.");
        }

        boolean actualizado = usuarioAdminService.actualizarContrasenaPorCorreo(correo, nueva);

        if (actualizado) {
            return ResponseEntity.ok("Contraseña actualizada correctamente.");
        } else {
            return ResponseEntity.status(500).body("Error al actualizar contraseña.");
        }
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioAdmin usuario) {
        System.out.println(" Intentando login con: " + usuario.getUsername() + " / " + usuario.getPassword());

        UsuarioAdmin encontrado = usuarioAdminService.login(usuario.getUsername(), usuario.getPassword());

        if (encontrado != null) {
            System.out.println(" Encontrado: estado = " + encontrado.getEstado());
        } else {
            System.out.println(" No se encontró el usuario.");
        }

        if (encontrado != null && encontrado.getEstado() == 1) {
            return ResponseEntity.ok("Acceso concedido");
        } else {
            return ResponseEntity.status(401).body("Credenciales inválidas o usuario inactivo");
        }
    }
    @PostMapping("/enviar-password")
    public ResponseEntity<?> enviarPasswordAlCorreo(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");

        if (correo == null || correo.isEmpty()) {
            return ResponseEntity.badRequest().body("El correo es obligatorio.");
        }

        String password = usuarioAdminService.obtenerPasswordPorCorreo(correo);

        if (password == null) {
            return ResponseEntity.status(404).body("No se encontró una cuenta con ese correo.");
        }

        // Enviar contraseña al correo
        usuarioAdminService.enviarPasswordPorCorreo(correo, password);

        return ResponseEntity.ok("Tu contraseña actual fue enviada a tu correo.");
    }

}
