package com.biblioteca.backend.service;

import com.biblioteca.backend.model.Recuperacion;
import com.biblioteca.backend.repository.RecuperacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Random;

@Service
public class RecuperacionService {

    @Autowired
    private RecuperacionRepository repository;

    @Autowired
    private EmailService emailService;

    public String crearSolicitud(Recuperacion rec) {
        // 1. Validar máximo 2 por día
        int totalHoy = repository.contarSolicitudesHoy(rec.getCorreo());
        if (totalHoy >= 2) {
            return "Solo se permiten 2 solicitudes por día.";
        }

        // 2. Generar código aleatorio
        String codigo = String.format("%06d", new Random().nextInt(999999));
        rec.setCodigo(codigo);
        rec.setFecha(LocalDate.now());  // Asegúrate que el modelo tenga este campo

        // 3. Guardar en BD
        String estado = repository.crearSolicitud(rec);

        // 4. Enviar por correo
        if ("ok".equals(estado)) {
            emailService.enviarCodigo(rec.getCorreo(), codigo);
        }

        return estado;
    }

    public boolean validarCodigo(Recuperacion rec) {
        return repository.validarCodigo(rec);
    }

    public void marcarComoResuelto(Recuperacion rec) {
        repository.marcarComoResuelto(rec);
    }
}
