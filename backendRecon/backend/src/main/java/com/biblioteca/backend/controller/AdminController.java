package com.biblioteca.backend.controller;

import com.biblioteca.backend.exception.BadRequestException;
import com.biblioteca.backend.model.Admin;
import com.biblioteca.backend.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping
    public List<Admin> listarAdministradores() {
        return adminService.listar();
    }

    @GetMapping("/{id}")
    public Admin obtenerAdministradorPorId(@PathVariable int id) {
        return adminService.buscarPorId(id);
    }

    @PostMapping("/crear")
    public int crearAdministrador(@Valid @RequestBody Admin admin) {
        if (admin.getUsuario() == null || admin.getUsuario().trim().isEmpty()) {
            throw new BadRequestException("El campo 'usuario' es obligatorio.");
        }
        if (admin.getContrasena() == null || admin.getContrasena().trim().isEmpty()) {
            throw new BadRequestException("El campo 'contraseña' es obligatorio.");
        }
        return adminService.crear(admin);
    }

    @PutMapping("/actualizar")
    public void actualizarAdministrador(@RequestBody Admin admin) {
        if (admin.getId() <= 0) {
            throw new BadRequestException("Debe proporcionar un ID válido.");
        }
        adminService.actualizar(admin);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminarAdministrador(@PathVariable int id) {
        adminService.eliminar(id);
    }

    // Nuevo endpoint para login de administrador
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Admin admin) {
        if (admin.getUsuario() == null || admin.getContrasena() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario y contraseña requeridos.");
        }

        Admin existe = adminService.login(admin.getUsuario(), admin.getContrasena());
        if (existe != null) {
            return ResponseEntity.ok("Acceso permitido");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectos");
        }
    }
}
