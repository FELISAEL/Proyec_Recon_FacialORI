package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Acceso;
import com.biblioteca.backend.repository.AccesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class AccesoService {

    @Autowired
    private AccesoRepository accesoRepository;

    public void registrar(Acceso acceso) {
        accesoRepository.registrarAcceso(acceso);
    }

    public List<Acceso> listar() {
        return accesoRepository.listarAccesos();
    }

}
