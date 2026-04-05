package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.Rostro;
import com.biblioteca.backend.service.RostroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rostros")
public class RostroController {

    @Autowired
    private RostroService rostroService;

    @PostMapping
    public int crear(@RequestBody Rostro rostro) {
        return rostroService.crear(rostro);
    }

    @GetMapping
    public List<Rostro> listarTodos() {
        return rostroService.listarTodos();
    }

    @GetMapping("/{id}")
    public Rostro buscarPorId(@PathVariable int id) {return rostroService.buscarPorId(id);

    }

}
