package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Empleado;
import com.biblioteca.backend.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que gestiona la lógica de negocio relacionada con los empleados.
 * Utiliza el repositorio para acceder a la base de datos.
 */
@Service
public class EmpleadoService {

    // Inyección del repositorio que accede a la base de datos
    @Autowired
    private EmpleadoRepository empleadoRepository;

    /**
     * Registra un nuevo empleado.
     * @param empleado Objeto con los datos del nuevo empleado.
     */
    public void crear(Empleado empleado) {
        empleadoRepository.crear(empleado);
    }

    /**
     * Obtiene una lista de todos los empleados.
     * @return Lista de objetos Empleado.
     */
    public List<Empleado> listarTodos() {
        return empleadoRepository.listarTodos();
    }

    /**
     * Busca un empleado por su ID.
     * @param id Identificador del empleado.
     * @return Objeto Empleado encontrado.
     */
    public Empleado buscarPorId(int id) {
        return empleadoRepository.buscarPorId(id);
    }

    /**
     * Actualiza la información de un empleado existente.
     * @param empleado Objeto Empleado con datos actualizados.
     */
    public void actualizar(Empleado empleado) {
        empleadoRepository.actualizar(empleado);
    }

    /**
     * Elimina lógicamente o físicamente un empleado por ID.
     * @param id Identificador del empleado a eliminar.
     */
    public void eliminar(int id) {
        empleadoRepository.eliminar(id);
    }

    /**
     * Verifica un empleado mediante su encoding facial.
     * Usado en el reconocimiento facial para validar identidad.
     * @param encoding Cadena base64 o vector de reconocimiento facial.
     * @return Objeto Empleado coincidente o null si no se encuentra.
     */
    public Empleado verificarPorEncoding(String encoding) {
        return empleadoRepository.verificarPorEncoding(encoding);
    }

    /**
     * Lista los empleados registrados en la fecha actual.
     * Útil para reportes diarios.
     * @return Lista de empleados registrados hoy.
     */
    public List<Empleado> listarRegistradosHoy() {
        return empleadoRepository.listarRegistradosHoy();
    }

}
