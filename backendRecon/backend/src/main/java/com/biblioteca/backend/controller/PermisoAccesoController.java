package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.PermisoAcceso;
import com.biblioteca.backend.service.PermisoAccesoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permisos-acceso")
@CrossOrigin(origins = "*")
public class PermisoAccesoController {

    @Autowired
    private PermisoAccesoService permisoAccesoService;

    @PostMapping
    public int registrar(@RequestBody PermisoAcceso permiso) {
        return permisoAccesoService.registrar(permiso);
    }

    @PutMapping
    public int actualizar(@RequestBody PermisoAcceso permiso) {
        return permisoAccesoService.actualizar(permiso);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        permisoAccesoService.eliminar(id);
    }

    @GetMapping
    public List<PermisoAcceso> listarTodos() {
        return permisoAccesoService.listarTodos();
    }

    @GetMapping("/{id}")
    public PermisoAcceso buscarPorId(@PathVariable int id) {
        return permisoAccesoService.buscarPorId(id);
    }

    @GetMapping("/puesto/{puesto}")
    public List<PermisoAcceso> buscarPorPuesto(@PathVariable String puesto) {
        return permisoAccesoService.buscarPorPuesto(puesto);
    }
}
