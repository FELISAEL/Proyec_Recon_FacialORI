package com.biblioteca.backend.service;

import com.biblioteca.backend.model.IntentoFallido;
import com.biblioteca.backend.repository.IntentoFallidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Servicio que gestiona la lógica de negocio relacionada con los intentos fallidos.
 * Actúa como intermediario entre el controlador y el repositorio.
 */
@Service
public class IntentoFallidoService {

    @Autowired
    private IntentoFallidoRepository intentoFallidoRepository;

    /**
     * Registra un nuevo intento fallido.
     * @param intento Objeto con los datos a registrar.
     * @return ID generado por la base de datos.
     */
    public int registrar(IntentoFallido intento) {
        return intentoFallidoRepository.registrar(intento);
    }

    /**
     * Actualiza un intento fallido existente.
     * @param intento Objeto con los nuevos datos.
     * @return Resultado de la operación.
     */
    public int actualizar(IntentoFallido intento) {
        return intentoFallidoRepository.actualizar(intento);
    }

    /**
     * Elimina un intento fallido por ID.
     * @param id ID del intento a eliminar.
     */
    public void eliminar(int id) {
        intentoFallidoRepository.eliminar(id);
    }

    /**
     * Lista todos los intentos fallidos con nombre del empleado incluido.
     * @return Lista de mapas con la información detallada.
     */
    public List<Map<String, Object>> listarTodos() {
        return intentoFallidoRepository.listarIntentosConNombre();
    }

    /**
     * Busca un intento fallido específico por su ID.
     * @param id ID del intento.
     * @return Objeto IntentoFallido correspondiente.
     */
    public IntentoFallido buscarPorId(int id) {
        return intentoFallidoRepository.buscarPorId(id);
    }

    /**
     * Lista los intentos fallidos del día actual, incluyendo nombre del empleado.
     * @return Lista de intentos fallidos de hoy.
     */
    public List<Map<String, Object>> listarIntentosDeHoy() {
        return intentoFallidoRepository.listarIntentosConNombre();
    }
}
