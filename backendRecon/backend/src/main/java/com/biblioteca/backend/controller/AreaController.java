package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.Area;
import com.biblioteca.backend.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/areas")
@CrossOrigin(origins = "*")
public class AreaController {

    @Autowired
    private AreaService areaService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Area area) {
        try {
            Area nueva = areaService.insertar(area);
            return ResponseEntity.ok(nueva);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al crear área"));
        }
    }

    @PutMapping
    public ResponseEntity<?> actualizar(@RequestBody Area area) {
        try {
            areaService.actualizar(area);
            return ResponseEntity.ok(Collections.singletonMap("mensaje", "Área actualizada correctamente"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al actualizar área"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            areaService.eliminar(id);
            return ResponseEntity.ok(Collections.singletonMap("mensaje", "Área eliminada correctamente"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al eliminar área"));
        }
    }

    @GetMapping
    public ResponseEntity<List<Area>> listar() {
        return ResponseEntity.ok(areaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        try {
            Area area = areaService.buscarPorId(id);
            return ResponseEntity.ok(area);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Collections.singletonMap("error", "Área no encontrada"));
        }
    }

    @PatchMapping("/{id}/estado/{estado}")
    public ResponseEntity<?> cambiarEstado(@PathVariable int id, @PathVariable int estado) {
        try {
            areaService.cambiarEstado(id, estado);
            return ResponseEntity.ok(Collections.singletonMap("mensaje", "Estado actualizado correctamente"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al cambiar estado"));
        }
    }
}
