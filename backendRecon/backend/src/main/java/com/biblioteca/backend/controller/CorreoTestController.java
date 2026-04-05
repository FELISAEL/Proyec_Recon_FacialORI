package com.biblioteca.backend.controller;

import com.biblioteca.backend.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test-correo")
@CrossOrigin(origins = "*")
public class CorreoTestController {

    @Autowired
    private EmailService emailService;

    @PostMapping
    public String enviarPrueba(@RequestParam String para, @RequestParam String codigo) {
        try {
            emailService.enviarCodigo(para, codigo);
            return "📨 Correo enviado correctamente a " + para;
        } catch (Exception e) {
            return " Error al enviar correo: " + e.getMessage();
        }
    }
}
