package com.biblioteca.backend.service;

import com.biblioteca.backend.model.PermisoAcceso;
import com.biblioteca.backend.repository.PermisoAccesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermisoAccesoService {

    @Autowired
    private PermisoAccesoRepository permisoAccesoRepository;

    public int registrar(PermisoAcceso permiso) {return permisoAccesoRepository.registrar(permiso);
    }

    public int actualizar(PermisoAcceso permiso) {return permisoAccesoRepository.actualizar(permiso);
    }

    public void eliminar(int id) {permisoAccesoRepository.eliminar(id);
    }

    public List<PermisoAcceso> listarTodos() {return permisoAccesoRepository.listarTodos();
    }

    public PermisoAcceso buscarPorId(int id) {return permisoAccesoRepository.buscarPorId(id);
    }

    public List<PermisoAcceso> buscarPorPuesto(String puesto) {return permisoAccesoRepository.buscarPorPuesto(puesto);
    }
}
