package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.PuestoAdmin;
import com.biblioteca.backend.service.PuestosAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/puestos-admin")
@CrossOrigin(origins = "*")
public class PuestosAdminController {

    @Autowired
    private PuestosAdminService puestosAdminService;

    @PostMapping
    public int registrar(@RequestBody PuestoAdmin puesto) {
        return puestosAdminService.registrar(puesto);
    }

    @PutMapping
    public int actualizar(@RequestBody PuestoAdmin puesto) {
        return puestosAdminService.actualizar(puesto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        puestosAdminService.eliminar(id);
    }

    @GetMapping
    public List<PuestoAdmin> listarTodos() {
        return puestosAdminService.listarTodos();
    }

    @GetMapping("/{id}")
    public PuestoAdmin buscarPorId(@PathVariable int id) {
        return puestosAdminService.buscarPorId(id);
    }
}
