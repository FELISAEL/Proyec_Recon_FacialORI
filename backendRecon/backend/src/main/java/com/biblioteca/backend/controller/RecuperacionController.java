package com.biblioteca.backend.controller;

import com.biblioteca.backend.model.Recuperacion;
import com.biblioteca.backend.service.RecuperacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recuperacion")
@CrossOrigin(origins = "*")
public class RecuperacionController {

    @Autowired
    private RecuperacionService service;

    // 1. Enviar solicitud de recuperación (correo o mensaje)
    @PostMapping("/solicitud")
    public String solicitarCodigo(@RequestBody Recuperacion rec) {
        String respuesta = service.crearSolicitud(rec);
        return respuesta.equals("ok") ? "Solicitud enviada con éxito" : "Ya superó el límite diario o ocurrió un error";
    }

    // 2. Validar código de recuperación (devuelve true/false)
    @PostMapping("/validar")
    public boolean validarCodigo(@RequestBody Recuperacion rec) {
        return service.validarCodigo(rec);
    }

    // 3. Marcar solicitud como resuelta después de validar
    @PostMapping("/resuelto")
    public String marcarComoResuelto(@RequestBody Recuperacion rec) {
        service.marcarComoResuelto(rec);
        return "Solicitud completada correctamente";
    }
}
