package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Area;
import com.biblioteca.backend.repository.AreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AreaService {

    @Autowired
    private AreaRepository areaRepository;

    public Area insertar(Area area) {
        return areaRepository.insertar(area);
    }

    public void actualizar(Area area) {
        areaRepository.actualizar(area);
    }

    public void eliminar(int id) {
        areaRepository.eliminar(id);
    }

    public List<Area> listar() {
        return areaRepository.listar();
    }

    public Area buscarPorId(int id) {
        return areaRepository.buscarPorId(id);
    }

    public void cambiarEstado(int id, int estado) {
        areaRepository.cambiarEstado(id, estado);
    }
}
