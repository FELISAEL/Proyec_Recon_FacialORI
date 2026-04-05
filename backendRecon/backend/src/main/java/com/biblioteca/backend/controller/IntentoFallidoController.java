package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.IntentoFallido;
import com.biblioteca.backend.service.IntentoFallidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar los intentos fallidos.
 * Expone endpoints para registrar, actualizar, eliminar y consultar intentos de acceso no autorizados.
 */
@RestController
@RequestMapping("/api/intentos")
@CrossOrigin(origins = "*") // Permite llamadas desde cualquier origen (CORS)
public class IntentoFallidoController {

    @Autowired
    private IntentoFallidoService intentoFallidoService;

    /**
     * Endpoint para registrar un nuevo intento fallido.
     * @param intento Objeto IntentoFallido con los datos a registrar.
     * @return ID generado tras el registro.
     */
    @PostMapping
    public int registrar(@Valid @RequestBody IntentoFallido intento) {
        return intentoFallidoService.registrar(intento);
    }

    /**
     * Endpoint para actualizar un intento existente.
     * @param intento Objeto con los datos actualizados.
     * @return Resultado de la operación (1 si fue exitoso).
     */
    @PutMapping
    public int actualizar(@RequestBody IntentoFallido intento) {
        return intentoFallidoService.actualizar(intento);
    }

    /**
     * Endpoint para eliminar un intento fallido por su ID.
     * @param id Identificador del intento a eliminar.
     */
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        intentoFallidoService.eliminar(id);
    }

    /**
     * Endpoint para listar todos los intentos fallidos.
     * Incluye detalles como el nombre del empleado.
     * @return Lista de mapas con los datos de cada intento.
     */
    @GetMapping
    public List<Map<String, Object>> listarTodos() {
        return intentoFallidoService.listarTodos();  // ← Aquí usamos el que trae nombre_empleado
    }

    /**
     * Endpoint para buscar un intento fallido por ID.
     * @param id Identificador del intento.
     * @return Objeto IntentoFallido correspondiente.
     */
    @GetMapping("/{id}")
    public IntentoFallido buscarPorId(@PathVariable int id) {
        return intentoFallidoService.buscarPorId(id);
    }

    /**
     * Endpoint para obtener los intentos fallidos del día actual.
     * @return Lista de intentos ocurridos hoy.
     */
    @GetMapping("/intentos/hoy")
    public List<Map<String, Object>> listarDeHoy() {
        return intentoFallidoService.listarIntentosDeHoy();
    }
}
