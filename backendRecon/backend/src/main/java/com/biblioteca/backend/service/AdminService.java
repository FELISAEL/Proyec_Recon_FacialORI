package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Admin;
import com.biblioteca.backend.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;


    public int crear(Admin admin) {
        if (adminRepository.existeUsuario(admin.getUsuario())) {
            throw new IllegalArgumentException("El usuario ya existe, elija otro nombre de usuario.");
        }
        return adminRepository.registrar(admin);
    }

    public void actualizar(Admin admin) {
        adminRepository.actualizar(admin);
    }

    public void eliminar(int id) {
        adminRepository.eliminar(id);
    }

    public List<Admin> listar() {
        return adminRepository.listar();
    }

    public Admin buscarPorId(int id) {
        return adminRepository.buscarPorId(id);
    }
    // ✅ Método login agregado aquí correctamente
    public Admin login(String usuario, String password) {
        return adminRepository.login(usuario, password);
    }
}
