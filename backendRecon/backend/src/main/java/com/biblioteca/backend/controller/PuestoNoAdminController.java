package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.PuestoNoAdmin;
import com.biblioteca.backend.service.PuestoNoAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar los puestos no administrativos (operativos).
 */
@RestController
@RequestMapping("/api/puestos-no-admin")
@CrossOrigin(origins = "*")
public class PuestoNoAdminController {

    @Autowired
    private PuestoNoAdminService service;

    /**
     * Registra un nuevo puesto operativo.
     * @param puesto Objeto con los datos del puesto.
     * @return ResponseEntity con mensaje de éxito y código 201.
     */
    @PostMapping
    public ResponseEntity<String> registrar(@RequestBody PuestoNoAdmin puesto) {
        int idGenerado = service.registrar(puesto);
        return ResponseEntity.status(201).body("✅ Puesto registrado con ID: " + idGenerado);
    }

    /**
     * Actualiza un puesto existente.
     * @param puesto Objeto con ID y datos actualizados.
     * @return ResponseEntity con mensaje de éxito.
     */
    @PutMapping
    public ResponseEntity<String> actualizar(@RequestBody PuestoNoAdmin puesto) {
        int idActualizado = service.actualizar(puesto);
        return ResponseEntity.ok("✅ Puesto actualizado con ID: " + idActualizado);
    }

    /**
     * Elimina lógicamente un puesto por ID.
     * @param id ID del puesto.
     * @return ResponseEntity con mensaje de confirmación.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok("🗑️ Puesto eliminado correctamente (ID: " + id + ")");
    }

    /**
     * Lista todos los puestos operativos activos.
     * @return Lista de objetos PuestoNoAdmin.
     */
    @GetMapping
    public ResponseEntity<List<PuestoNoAdmin>> listarTodos() {
        List<PuestoNoAdmin> lista = service.listarTodos();
        return ResponseEntity.ok(lista);
    }

    /**
     * Busca un puesto por ID.
     * @param id ID del puesto.
     * @return Objeto PuestoNoAdmin encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        PuestoNoAdmin puesto = service.buscarPorId(id);
        if (puesto != null) {
            return ResponseEntity.ok(puesto);
        } else {
            return ResponseEntity.status(404).body("⚠️ Puesto no encontrado con ID: " + id);
        }
    }
}
