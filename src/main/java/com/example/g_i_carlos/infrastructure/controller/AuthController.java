package com.example.g_i_carlos.infrastructure.controller;

import com.example.g_i_carlos.application.dto.LoginDTO;
import com.example.g_i_carlos.application.dto.RegistroDTO;
import com.example.g_i_carlos.application.service.UsuarioService;
import com.example.g_i_carlos.domain.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody LoginDTO loginDTO) {
        Usuario usuario = usuarioService.login(loginDTO.getUsername(), loginDTO.getPassword());
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.status(401).build();
        }
    }

    @PostMapping("/registro")
    public ResponseEntity<String> registrar(@RequestBody RegistroDTO registroDTO) {
        boolean registrado = usuarioService.registrarUsuario(
                registroDTO.getUsername(),
                registroDTO.getPassword(),
                registroDTO.getRol()
        );

        if (registrado) {
            return ResponseEntity.ok("Usuario registrado correctamente");
        } else {
            return ResponseEntity.status(400).body("El nombre de usuario ya existe");
        }
    }
}