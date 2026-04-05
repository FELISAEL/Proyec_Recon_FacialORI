package com.biblioteca.backend.service;

import com.biblioteca.backend.model.PuestoNoAdmin;
import com.biblioteca.backend.repository.PuestoNoAdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marca esta clase como un componente de servicio para ser gestionado por Spring (inyección de dependencias).
public class PuestoNoAdminService {

    @Autowired // Inyección automática del repositorio PuestoNoAdminRepository
    private PuestoNoAdminRepository repository;

    /**
     * Registra un nuevo puesto no administrativo.
     * @param puesto Objeto PuestoNoAdmin a registrar.
     * @return ID generado del nuevo registro.
     */
    public int registrar(PuestoNoAdmin puesto) {
        return repository.registrar(puesto);
    }

    /**
     * Actualiza los datos de un puesto existente.
     * @param puesto Objeto PuestoNoAdmin con datos actualizados.
     * @return ID del puesto actualizado.
     */
    public int actualizar(PuestoNoAdmin puesto) {
        return repository.actualizar(puesto);
    }

    /**
     * Realiza una eliminación lógica o total del puesto (dependiendo del repositorio).
     * @param id ID del puesto a eliminar.
     */
    public void eliminar(int id) {
        repository.eliminar(id);
    }

    /**
     * Retorna una lista de todos los puestos no administrativos registrados.
     * @return Lista de objetos PuestoNoAdmin.
     */
    public List<PuestoNoAdmin> listarTodos() {
        return repository.listarTodos();
    }

    /**
     * Busca un puesto no administrativo por su ID.
     * @param id Identificador del puesto.
     * @return Objeto PuestoNoAdmin encontrado o null si no existe.
     */
    public PuestoNoAdmin buscarPorId(int id) {
        return repository.buscarPorId(id);
    }
}
