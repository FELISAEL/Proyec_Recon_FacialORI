package com.biblioteca.backend.service;

import com.biblioteca.backend.model.PuestoAdmin;
import com.biblioteca.backend.repository.PuestosAdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PuestosAdminService {

    @Autowired
    private PuestosAdminRepository puestosAdminRepository;

    public int registrar(PuestoAdmin puesto) {
        return puestosAdminRepository.registrar(puesto);
    }

    public int actualizar(PuestoAdmin puesto) {
        return puestosAdminRepository.actualizar(puesto);
    }

    public void eliminar(int id) {
        puestosAdminRepository.eliminar(id);
    }

    public List<PuestoAdmin> listarTodos() {
        return puestosAdminRepository.listarTodos();
    }

    public PuestoAdmin buscarPorId(int id) {
        return puestosAdminRepository.buscarPorId(id);
    }
}
