package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.Empleado;
import com.biblioteca.backend.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar operaciones CRUD de Empleados.
 */
@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*")  // Permite peticiones desde cualquier origen (CORS)
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    /**
     * Crea un nuevo empleado.
     * @param empleado Datos del empleado a registrar.
     */
    @PostMapping
    public void crear(@RequestBody Empleado empleado) {
        empleadoService.crear(empleado);
        // Alerta en consola (buena práctica sería usar un Logger)
        System.out.println("Empleado creado: " + empleado.getNombre() + " - " + empleado.getDpi());
    }

    /**
     * Obtiene todos los empleados registrados.
     * @return Lista de empleados.
     */
    @GetMapping
    public List<Empleado> listar() {
        return empleadoService.listarTodos();
    }

    /**
     * Busca un empleado por su ID.
     * @param id ID del empleado.
     * @return Empleado encontrado.
     */
    @GetMapping("/{id}")
    public Empleado buscarPorId(@PathVariable int id) {
        return empleadoService.buscarPorId(id);
    }

    /**
     * Actualiza la información de un empleado.
     * @param empleado Datos del empleado con cambios.
     */
    @PutMapping
    public void actualizar(@RequestBody Empleado empleado) {
        empleadoService.actualizar(empleado);
        System.out.println("Empleado actualizado: " + empleado.getId());
    }

    /**
     * Elimina un empleado por su ID.
     * @param id ID del empleado a eliminar.
     */
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        empleadoService.eliminar(id);
        System.out.println("Empleado eliminado: " + id);
    }

    /**
     * Verifica un empleado a partir de su encoding facial.
     * @param empleado Objeto con el encoding facial.
     * @return Empleado verificado o null si no coincide.
     */
    @PostMapping("/verificar")
    public Empleado verificarPorEncoding(@RequestBody Empleado empleado) {
        System.out.println("Recibido encoding desde cliente:");
        System.out.println(empleado.getEncoding());
        return empleadoService.verificarPorEncoding(empleado.getEncoding());
    }

    /**
     * Obtiene los empleados registrados en el día actual.
     * @return Lista de empleados registrados hoy.
     */
    @GetMapping("/hoy")
    public ResponseEntity<List<Empleado>> obtenerRegistradosHoy() {
        List<Empleado> lista = empleadoService.listarRegistradosHoy();
        return ResponseEntity.ok(lista);
    }

}
