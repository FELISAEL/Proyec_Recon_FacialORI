package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Rostro;
import com.biblioteca.backend.repository.RostroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RostroService {

    @Autowired
    private RostroRepository rostroRepository;

    public int crear(Rostro rostro) {
        return rostroRepository.crear(rostro);
    }

    public List<Rostro> listarTodos() {
        return rostroRepository.listarTodos();
    }

    public Rostro buscarPorId(int id) {
        return rostroRepository.buscarPorId(id);
    }





}
