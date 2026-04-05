package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.RegistroAcceso;
import com.biblioteca.backend.service.RegistroAccesoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accesos")
@CrossOrigin(origins = "*")
public class RegistroAccesoController {

    @Autowired
    private RegistroAccesoService registroAccesoService;

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody RegistroAcceso acceso) {
        try {
            System.out.println("Intentando registrar acceso:");
            System.out.println("Empleado ID: " + acceso.getEmpleadoId());
            System.out.println("Resultado: " + acceso.getResultado());
            System.out.println("Motivo: " + acceso.getMotivo());
            System.out.println("Tipo: " + acceso.getTipo());
            System.out.println("Área: " + acceso.getArea());

            int id = registroAccesoService.registrar(acceso);
            return ResponseEntity.ok(Collections.singletonMap("id", id));
        } catch (Exception e) {
            System.err.println("Error al registrar acceso: " + e.getMessage());
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error interno al registrar acceso"));
        }
    }

    @PutMapping
    public ResponseEntity<?> actualizar(@RequestBody RegistroAcceso acceso) {
        try {
            System.out.println("Actualizando acceso ID: " + acceso.getId());
            int id = registroAccesoService.actualizar(acceso);
            return ResponseEntity.ok(Collections.singletonMap("id", id));
        } catch (Exception e) {
            System.err.println(" Error al actualizar acceso: " + e.getMessage());
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al actualizar acceso"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            registroAccesoService.eliminar(id);
            return ResponseEntity.ok(Collections.singletonMap("mensaje", "Acceso eliminado"));
        } catch (Exception e) {
            System.err.println(" Error al eliminar acceso: " + e.getMessage());
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Error al eliminar acceso"));
        }
    }

    @GetMapping
    public List<RegistroAcceso> listarTodos() {
        List<RegistroAcceso> accesos = registroAccesoService.listarTodos();
        accesos.forEach(a -> {
            System.out.println(" Acceso → Empleado: " + a.getNombreEmpleado() +
                    ", Área: " + a.getArea() +
                    ", Fecha: " + a.getFechaHora() +
                    ", Tipo: " + a.getTipo() +
                    ", Resultado: " + a.getResultado());
        });
        return accesos;
    }

    @GetMapping("/{id}")
    public RegistroAcceso buscarPorId(@PathVariable int id) {
        RegistroAcceso acceso = registroAccesoService.buscarPorId(id);
        System.out.println("🔎 Acceso encontrado: Empleado=" + acceso.getNombreEmpleado() +
                ", Área=" + acceso.getArea() +
                ", Fecha=" + acceso.getFechaHora());
        return acceso;
    }
    @GetMapping("/estadisticas")
    public ResponseEntity<?> obtenerEstadisticas() {
        try {
            Map<String, Object> estadisticas = registroAccesoService.obtenerEstadisticas();
            return ResponseEntity.ok(estadisticas);
        } catch (Exception e) {
            System.err.println("❌ Error al obtener estadísticas: " + e.getMessage());
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "No se pudieron obtener las estadísticas"));
        }
    }

    @GetMapping("/ingresos-hoy")
    public ResponseEntity<?> ingresosHoyConNombre() {
        try {
            List<Map<String, Object>> datos = registroAccesoService.obtenerIngresosHoyConNombre();
            return ResponseEntity.ok(datos);
        } catch (Exception e) {
            System.err.println("❌ Error al obtener ingresos con nombre: " + e.getMessage());
            return ResponseEntity.status(500).body("Error al obtener ingresos de hoy");
        }
    }
    @GetMapping("/registrados-hoy")
    public ResponseEntity<?> contarRegistradosHoy() {
        try {
            int hoy = registroAccesoService.contarRegistradosHoy();
            return ResponseEntity.ok(hoy);
        } catch (Exception e) {
            System.err.println("❌ Error al contar registros de hoy: " + e.getMessage());
            return ResponseEntity.status(500).body("Error al contar registros de hoy");
        }
    }

    @GetMapping("/hoy")
    public ResponseEntity<?> accesosDelDia() {
        try {
            List<RegistroAcceso> lista = registroAccesoService.obtenerAccesosDeHoy();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al obtener accesos del día");
        }
    }


}
