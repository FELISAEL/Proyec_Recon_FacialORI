package com.biblioteca.backend.service;

import com.biblioteca.backend.model.RegistroAcceso;
import com.biblioteca.backend.repository.RegistroAccesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RegistroAccesoService {

    @Autowired
    private RegistroAccesoRepository registroAccesoRepository;

    public int registrar(RegistroAcceso acceso) {
        // Validar que no se repita el tipo de acceso consecutivamente
        RegistroAcceso ultimo = null;
        try {
            ultimo = registroAccesoRepository.buscarUltimoAccesoPorEmpleado(acceso.getEmpleadoId());
        } catch (Exception e) {
            // Si no hay registros previos, no hay problema
            System.out.println("ℹ No se encontró último acceso: " + e.getMessage());
        }

        if (ultimo != null) {
            String ultimoTipo = ultimo.getTipo();
            String nuevoTipo = acceso.getTipo();

            // Validación: no permitir accesos consecutivos del mismo tipo
            if (ultimoTipo.equalsIgnoreCase(nuevoTipo)) {
                if (nuevoTipo.equalsIgnoreCase("Salida")) {
                    throw new IllegalArgumentException(" Acceso denegado: no puede registrar otra salida sin haber ingresado antes.");
                } else {
                    throw new IllegalArgumentException(" No se permite registrar múltiples accesos consecutivos del mismo tipo (" + nuevoTipo + ").");
                }
            } else {
                System.out.println(" Validación pasada: Último tipo = " + ultimoTipo + ", Nuevo tipo = " + nuevoTipo);
            }
        } else {
            System.out.println("ℹ No se encontró registro previo, se permite registrar.");
        }

        try {
            return registroAccesoRepository.registrar(acceso);
        } catch (org.springframework.dao.IncorrectResultSizeDataAccessException e) {
            // Ocurre si el SP no devuelve nada
            System.out.println(" Error: El procedimiento no devolvió un ID porque abortó el registro.");
            throw new IllegalArgumentException(" Acceso no registrado. El sistema no devolvió confirmación. Verifica si es un acceso repetido.");
        } catch (Exception ex) {
            // Otro error genérico
            System.out.println(" Error inesperado al registrar acceso: " + ex.getMessage());
            throw new RuntimeException("Error interno al registrar el acceso.");
        }
    }


    public int actualizar(RegistroAcceso acceso) {
        System.out.println(" Actualizando acceso ID: " + acceso.getId());
        return registroAccesoRepository.actualizar(acceso);
    }

    public void eliminar(int id) {
        System.out.println("🗑 Eliminando acceso ID: " + id);
        registroAccesoRepository.eliminar(id);
    }

    public List<RegistroAcceso> listarTodos() {
        List<RegistroAcceso> accesos = registroAccesoRepository.listarTodos();
        System.out.println(" Total accesos recuperados: " + accesos.size());
        return accesos;
    }

    public RegistroAcceso buscarPorId(int id) {
        System.out.println(" Buscando acceso por ID: " + id);
        return registroAccesoRepository.buscarPorId(id);
    }
    public Map<String, Object> obtenerEstadisticas() {
        int validos = registroAccesoRepository.contarPorResultado("Permitido");
        int fallidos = registroAccesoRepository.contarPorResultado("Denegado");
        int usuarios = registroAccesoRepository.contarUsuariosDistintos();

        // Nuevas estadísticas diarias
        int totalActivos = registroAccesoRepository.contarTotalEmpleadosActivos();
        int ingresaronHoy = registroAccesoRepository.contarIngresosHoy();
        String resumenIngresos = totalActivos + "/" +   ingresaronHoy; //  Corregido

        Map<String, Object> stats = new HashMap<>();
        stats.put("validos", validos);
        stats.put("fallidos", fallidos);
        stats.put("usuarios", usuarios);
        stats.put("resumenDiario", resumenIngresos); //  clave importante

        System.out.println(" Estadísticas → Permitidos: " + validos +
                ", Denegados: " + fallidos +
                ", Usuarios distintos: " + usuarios +
                ", Resumen diario: " + resumenIngresos);

        return stats;
    }
    public List<Map<String, Object>> obtenerIngresosHoyConNombre() {
        return registroAccesoRepository.listarIngresosHoyConNombre();
    }

    public int contarRegistradosHoy() {
        return registroAccesoRepository.contarRegistradosHoy();
    }

    public List<RegistroAcceso> obtenerAccesosDeHoy() {
        return registroAccesoRepository.listarAccesosDeHoy();
    }

}

